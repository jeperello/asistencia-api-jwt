package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentDni(Long dni);

    Optional<Attendance> findByStudentDniAndDate(Long studentId, LocalDate date);

    List<Attendance> findByDate(LocalDate date);

    List<Attendance> findByDateAndStatus(LocalDate date, Status status);

    Long deleteByStudentDniAndDate(Long dni, LocalDate date);
}
