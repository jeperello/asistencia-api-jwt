package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentDni(Long dni);
}
