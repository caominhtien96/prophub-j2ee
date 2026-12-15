package com.prophub.repository;

import com.prophub.entity.Report;
import com.prophub.enums.ReportStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {

    @EntityGraph(attributePaths = {"property", "reporter"})
    List<Report> findAllByOrderByCreatedAtDesc();

    long countByStatus(ReportStatus status);
}
