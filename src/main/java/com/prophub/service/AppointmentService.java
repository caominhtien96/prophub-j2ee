package com.prophub.service;

import com.prophub.dto.AppointmentRequest;
import com.prophub.entity.Appointment;
import com.prophub.enums.AppointmentStatus;

import java.util.List;

public interface AppointmentService {
    Appointment create(Long propertyId, Long buyerId, AppointmentRequest request);
    List<Appointment> findByBuyer(Long buyerId);
    List<Appointment> findByPropertyOwner(Long ownerId);
    void cancelByBuyer(Long appointmentId, Long buyerId);
    void updateStatusByOwner(Long appointmentId, AppointmentStatus status, Long ownerId, boolean isAdmin);
    long countAll();
}
