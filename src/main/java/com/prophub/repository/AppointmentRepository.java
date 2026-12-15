package com.prophub.repository;

import com.prophub.entity.Appointment;
import com.prophub.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @EntityGraph(attributePaths = {"property", "property.owner", "property.images", "buyer"})
    List<Appointment> findByBuyerIdOrderByCreatedAtDesc(Long buyerId);

    @EntityGraph(attributePaths = {"property", "property.owner", "property.images", "buyer"})
    List<Appointment> findByPropertyOwnerIdOrderByCreatedAtDesc(Long ownerId);

    @EntityGraph(attributePaths = {"property", "property.owner", "buyer"})
    Optional<Appointment> findWithDetailsById(Long id);

    long countByStatus(AppointmentStatus status);
}
