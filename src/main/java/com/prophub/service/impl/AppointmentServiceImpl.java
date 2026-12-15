package com.prophub.service.impl;

import com.prophub.dto.AppointmentRequest;
import com.prophub.entity.Appointment;
import com.prophub.entity.Property;
import com.prophub.entity.User;
import com.prophub.enums.AppointmentStatus;
import com.prophub.enums.PropertyStatus;
import com.prophub.exception.AccessDeniedBusinessException;
import com.prophub.exception.BadRequestException;
import com.prophub.exception.ResourceNotFoundException;
import com.prophub.repository.AppointmentRepository;
import com.prophub.repository.PropertyRepository;
import com.prophub.repository.UserRepository;
import com.prophub.service.AppointmentService;
import com.prophub.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AppointmentRepository appointmentRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @Override
    @Transactional
    public Appointment create(Long propertyId, Long buyerId, AppointmentRequest request) {
        Property property = propertyRepository.findWithDetailsById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bất động sản #" + propertyId));
        if (property.getStatus() != PropertyStatus.APPROVED) {
            throw new BadRequestException("Tin bất động sản này hiện không mở đặt lịch xem nhà.");
        }
        if (property.getOwner().getId().equals(buyerId)) {
            throw new BadRequestException("Bạn không thể tự đặt lịch xem tin đăng của chính mình.");
        }

        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản người dùng."));

        Appointment appointment = Appointment.builder()
                .property(property)
                .buyer(buyer)
                .appointmentTime(request.getAppointmentTime())
                .note(request.getNote() != null ? request.getNote().trim() : null)
                .status(AppointmentStatus.PENDING)
                .build();

        Appointment saved = appointmentRepository.save(appointment);

        emailService.sendSimpleEmail(
                property.getOwner().getEmail(),
                "[PropHub] Bạn có lịch hẹn xem nhà mới",
                String.format(
                        "Xin chào %s,\n\nKhách hàng %s (%s) đã đặt lịch xem bất động sản \"%s\" vào lúc %s.\nGhi chú: %s\n\nVui lòng đăng nhập vào PropHub để xác nhận lịch hẹn.",
                        property.getOwner().getFullName(),
                        buyer.getFullName(),
                        buyer.getPhone() != null ? buyer.getPhone() : buyer.getEmail(),
                        property.getTitle(),
                        request.getAppointmentTime().format(FMT),
                        saved.getNote() != null ? saved.getNote() : "(Không có)"
                )
        );
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Appointment> findByBuyer(Long buyerId) {
        return appointmentRepository.findByBuyerIdOrderByCreatedAtDesc(buyerId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Appointment> findByPropertyOwner(Long ownerId) {
        return appointmentRepository.findByPropertyOwnerIdOrderByCreatedAtDesc(ownerId);
    }

    @Override
    @Transactional
    public void cancelByBuyer(Long appointmentId, Long buyerId) {
        Appointment appointment = appointmentRepository.findWithDetailsById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lịch hẹn #" + appointmentId));
        if (!appointment.getBuyer().getId().equals(buyerId)) {
            throw new AccessDeniedBusinessException("Bạn không có quyền hủy lịch hẹn này.");
        }
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new BadRequestException("Không thể hủy lịch hẹn đã hoàn thành.");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    @Override
    @Transactional
    public void updateStatusByOwner(Long appointmentId, AppointmentStatus status, Long ownerId, boolean isAdmin) {
        Appointment appointment = appointmentRepository.findWithDetailsById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lịch hẹn #" + appointmentId));
        if (!isAdmin && !appointment.getProperty().getOwner().getId().equals(ownerId)) {
            throw new AccessDeniedBusinessException("Bạn không có quyền xử lý lịch hẹn này.");
        }
        appointment.setStatus(status);
        appointmentRepository.save(appointment);

        emailService.sendSimpleEmail(
                appointment.getBuyer().getEmail(),
                "[PropHub] Cập nhật trạng thái lịch hẹn xem nhà",
                String.format(
                        "Xin chào %s,\n\nLịch hẹn xem bất động sản \"%s\" lúc %s đã được chuyển sang trạng thái: %s.",
                        appointment.getBuyer().getFullName(),
                        appointment.getProperty().getTitle(),
                        appointment.getAppointmentTime().format(FMT),
                        status.getDisplayName()
                )
        );
    }

    @Override
    @Transactional(readOnly = true)
    public long countAll() {
        return appointmentRepository.count();
    }
}
