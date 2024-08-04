package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.AttendanceReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceReportRepository extends JpaRepository<AttendanceReport, Long> {

}