package com.example.demo.service;

import com.example.demo.entity.Report;
import com.example.demo.enums.ReportStatus;
import com.example.demo.repository.ReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    // 1. Создать новый отчёт (статус CREATED)
    @Transactional
    public Report createReport(Integer auditorId, Integer employeeId, String fileLink) {
        Report report = new Report();
        report.setAuditorId(auditorId);
        report.setEmployeeId(employeeId);
        report.setFormationDate(LocalDateTime.now());
        report.setFileLink(fileLink);
        report.setStatus(ReportStatus.CREATED);

        return reportRepository.save(report);
    }

    // 2. Изменить статус отчёта
    @Transactional
    public Report changeStatus(Integer reportId, ReportStatus newStatus) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Отчёт с id " + reportId + " не найден"));

        report.setStatus(newStatus);
        return reportRepository.save(report);
    }

    // 3. Начать отчёт (статус ACTIVE)
    @Transactional
    public Report startReport(Integer reportId) {
        return changeStatus(reportId, ReportStatus.ACTIVE);
    }

    // 4. Завершить отчёт (статус COMPLETED)
    @Transactional
    public Report completeReport(Integer reportId) {
        return changeStatus(reportId, ReportStatus.COMPLETED);
    }

    // 5. Отменить отчёт (статус CANCELLED)
    @Transactional
    public Report cancelReport(Integer reportId) {
        return changeStatus(reportId, ReportStatus.CANCELLED);
    }

    // 6. Получить все отчёты
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    // 7. Получить отчёт по id
    public Report getReportById(Integer id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Отчёт с id " + id + " не найден"));
    }

    // 8. Получить отчёты по статусу
    public List<Report> getReportsByStatus(ReportStatus status) {
        return reportRepository.findByStatus(status);
    }
}