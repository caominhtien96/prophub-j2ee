package com.prophub.service;

import com.prophub.dto.ReportRequest;
import com.prophub.entity.Report;

import java.util.List;

public interface ReportService {
    Report create(Long propertyId, Long reporterId, ReportRequest request);
    List<Report> findAll();
    void resolve(Long reportId);
    long countOpen();
}
