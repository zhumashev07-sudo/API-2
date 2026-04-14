package com.example.demo.controller;

import com.example.demo.entity.Report;
import com.example.demo.enums.ReportStatus;
import com.example.demo.service.ReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // POST /api/reports?auditorId=1&employeeId=2&fileLink=link
    @PostMapping
    public ResponseEntity<Report> createReport(
            @RequestParam Integer auditorId,
            @RequestParam Integer employeeId,
            @RequestParam(required = false) String fileLink) {

        Report newReport = reportService.createReport(auditorId, employeeId, fileLink);
        return new ResponseEntity<>(newReport, HttpStatus.CREATED);
    }

    // PUT /api/reports/{id}/start
    @PutMapping("/{id}/start")
    public ResponseEntity<Report> startReport(@PathVariable Integer id) {
        return ResponseEntity.ok(reportService.startReport(id));
    }

    // PUT /api/reports/{id}/complete
    @PutMapping("/{id}/complete")
    public ResponseEntity<Report> completeReport(@PathVariable Integer id) {
        return ResponseEntity.ok(reportService.completeReport(id));
    }

    // PUT /api/reports/{id}/cancel
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Report> cancelReport(@PathVariable Integer id) {
        return ResponseEntity.ok(reportService.cancelReport(id));
    }

    // GET /api/reports
    @GetMapping
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    // GET /api/reports/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Report> getReportById(@PathVariable Integer id) {
        return ResponseEntity.ok(reportService.getReportById(id));
    }

    // GET /api/reports/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Report>> getReportsByStatus(@PathVariable String status) {
        try {
            ReportStatus reportStatus = ReportStatus.valueOf(status.toUpperCase());
            return ResponseEntity.ok(reportService.getReportsByStatus(reportStatus));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}