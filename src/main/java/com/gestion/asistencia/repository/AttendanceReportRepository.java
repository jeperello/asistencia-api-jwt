package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.AttendanceReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceReportRepository extends JpaRepository<AttendanceReport, Long> {

    Optional<AttendanceReport> getByDate(LocalDate date);
}