package org.example.micro.service;

import lombok.RequiredArgsConstructor;
import org.example.micro.entities.Report;
import org.example.micro.repositories.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final ReportRepository repository;

    public Report createReport(String type, String content) {
        Report report = new Report();
        report.setType(type);
        report.setContent(content);
        report.setCreatedAt(LocalDateTime.now());
        return repository.save(report);
    }

    public List<Report> getReportsByType(String type) {
        return repository.findByType(type);
    }
}
