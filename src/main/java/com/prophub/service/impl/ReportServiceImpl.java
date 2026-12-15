package com.prophub.service.impl;

import com.prophub.dto.ReportRequest;
import com.prophub.entity.Property;
import com.prophub.entity.Report;
import com.prophub.entity.User;
import com.prophub.enums.ReportStatus;
import com.prophub.exception.ResourceNotFoundException;
import com.prophub.repository.PropertyRepository;
import com.prophub.repository.ReportRepository;
import com.prophub.repository.UserRepository;
import com.prophub.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Report create(Long propertyId, Long reporterId, ReportRequest request) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bất động sản #" + propertyId));
        User reporter = userRepository.findById(reporterId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản người dùng."));

        Report report = Report.builder()
                .property(property)
                .reporter(reporter)
                .reason(request.getReason().trim())
                .status(ReportStatus.OPEN)
                .build();
        return reportRepository.save(report);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Report> findAll() {
        return reportRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    @Transactional
    public void resolve(Long reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy báo cáo #" + reportId));
        report.setStatus(ReportStatus.RESOLVED);
        reportRepository.save(report);
    }

    @Override
    @Transactional(readOnly = true)
    public long countOpen() {
        return reportRepository.countByStatus(ReportStatus.OPEN);
    }
}
