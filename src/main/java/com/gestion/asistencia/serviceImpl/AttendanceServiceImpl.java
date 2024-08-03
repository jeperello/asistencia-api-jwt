package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.AttendanceRepository;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
class AttendanceServiceImpl implements AttendanceService {
    @Autowired
    AttendanceRepository repository;
    @Autowired
    UserRepository userRepository;

    @Override
    public List<Attendance> getAll() {
        return repository.findAll();
    }

    @Override
    public Attendance create(AttendanceDto attendanceDto) {
        Long studentId = attendanceDto.getStudent_dni();
        Optional<UserInfo> userExist = Optional.ofNullable(userRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException(studentId, "Student")));
        UserInfo student = userExist.get();
        //TODO If exist attendance for this student in this day I want to update this one.
        Attendance attendance = attendanceDto.toEntity();
        attendance.setStudent(student);
        return repository.save(attendance);
    }

    @Override
    public List<Attendance> getAllAttendancesByStudentId(Long dni) {
        return repository.findByStudentDni(dni);
    }

}