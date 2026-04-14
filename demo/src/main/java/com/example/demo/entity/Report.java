package com.example.demo.entity;

import com.example.demo.enums.ReportStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"Отчёт\"")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_отчёта")
    private Integer id;

    @Column(name = "id_аудитора")
    private Integer auditorId;

    @Column(name = "id_сотрудника")
    private Integer employeeId;

    @Column(name = "\"Дата_формирования\"")
    private LocalDateTime formationDate;

    @Column(name = "\"Ссылка_на_файл\"")
    private String fileLink;

    @Enumerated(EnumType.STRING)
    @Column(name = "\"Статус\"")
    private ReportStatus status;

    // Конструкторы
    public Report() {
    }

    public Report(Integer auditorId, Integer employeeId, LocalDateTime formationDate, String fileLink, ReportStatus status) {
        this.auditorId = auditorId;
        this.employeeId = employeeId;
        this.formationDate = formationDate;
        this.fileLink = fileLink;
        this.status = status;
    }

    // Геттеры и сеттеры
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAuditorId() {
        return auditorId;
    }

    public void setAuditorId(Integer auditorId) {
        this.auditorId = auditorId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDateTime getFormationDate() {
        return formationDate;
    }

    public void setFormationDate(LocalDateTime formationDate) {
        this.formationDate = formationDate;
    }

    public String getFileLink() {
        return fileLink;
    }

    public void setFileLink(String fileLink) {
        this.fileLink = fileLink;
    }

    public ReportStatus getStatus() {
        return status;
    }

    public void setStatus(ReportStatus status) {
        this.status = status;
    }
}