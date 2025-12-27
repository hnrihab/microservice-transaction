package org.example.micro.controller;

import lombok.RequiredArgsConstructor;

import org.example.micro.entities.Report;
import org.example.micro.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService service;

    @PostMapping
    public Report create(@RequestBody Map<String, String> request) {
        return service.createReport(request.get("type"), request.get("content"));
    }

    @GetMapping("/type/{type}")
    public List<Report> getByType(@PathVariable String type) {
        return service.getReportsByType(type);
    }
}
