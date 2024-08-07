package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.dto.AttendanceUpdateDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Justification;
import com.gestion.asistencia.enums.Status;
import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.EnumNotFoundException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.provider.WeatherApiProvider;
import com.gestion.asistencia.repository.AttendanceRepository;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.AttendanceService;
import com.gestion.asistencia.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
class AttendanceServiceImpl implements AttendanceService {
    @Autowired
    AttendanceRepository repository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    StudentService studentService;
    @Autowired
    WeatherApiProvider serviceWeatherProvider;

    @Override
    public List<AttendanceDto> getAll() {
        return repository.findAll().stream().map(Attendance::toDTO).toList();
    }

    //TODO If exist attendance for this student in this day I want to update this one.
    // Se intento esto, pero recargo de logica el crear, decido crear un update y un control para el create
    // asi repartir las responsabilidades correspondientes
    @Override
    public Attendance create(AttendanceDto attendanceDto) {
        Long studentId = attendanceDto.getStudent_dni();
        LocalDate date = attendanceDto.getDate();
        Optional<UserInfo> userExist = Optional.ofNullable(userRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException(studentId, "Student")));
        UserInfo student = userExist.get();
        Optional<Attendance> attendanceOpt = repository.findByStudentDniAndDate(studentId, date);
        if(attendanceOpt.isPresent()) {
            throw new AlreadyExistException("Attendance for date " + date + " & student dni", studentId.toString());
        }
        Attendance attendance = attendanceDto.toEntity();
        attendance.setStudent(student);
        return repository.save(attendance);
    }

    @Override
    public List<AttendanceDto> getAllAttendancesByStudentId(Long dni) {
        return repository.findByStudentDni(dni).stream().map(Attendance::toDTO).toList();
    }

    @Override
    public Attendance update(AttendanceUpdateDto attendanceDto) {
        Long studentId = attendanceDto.getStudent_dni();
        LocalDate date = attendanceDto.getDate();
        Optional<Attendance> attendanceOpt = existAttendaceValidation(studentId, date);
        Attendance attendance = attendanceOpt.get();
        // TODO Creo que deberia ser obligatorio el dato justificacion frente al estado EXCUSED
        attendance.setStatus(validStatus(attendanceDto.getStatus()));
        attendance.setJustification(validJustification(attendanceDto.getJustification()));
        return repository.save(attendance);
    }

    // Controlo que no haya creada ningun registro de asistencia para este dia para no duplicar.
    // Tambien se podria borrar las del dia y crear las nuevas. - Esta opcion me gusta mas. prosigo con esto.
    // o actualizar las existentes. Esto deberia ser a pedido del cliente.
    // Habia agregado el check rain para chequear la weather api. pero se cargo de logica, decido hacer otro metodo.
    @Override
    public void justifyEnableGroupAttendances(String justification) {
        LocalDate today = LocalDate.now();
        Justification justificationEnum = validJustification(justification);
        existAnyAttendance(today);
        saveAttendaceEnabledStudent(today, justificationEnum, Status.EXCUSED);
    }

    private static Justification validJustification(String justification) {
        try {
            if (justification.isEmpty()){
                return null;
            }else {
                return Justification.valueOf(justification.replaceAll("\"", ""));
            }
        }catch (Exception e){
            throw new EnumNotFoundException("Please chose an exist justification: " + Arrays.toString(Justification.values()));
        }
    }

    private static Status validStatus(String statusS) {
        try {
            return Status.valueOf(statusS.replaceAll("\"", ""));
        }catch (Exception e){
            throw new EnumNotFoundException("Please chose an exist Status: " + Arrays.toString(Status.values()));
        }
    }

    @Override
    public void createAttendanceGroup(List<AttendanceDto> attendanceList) {
        for(AttendanceDto attendanceDto :attendanceList) {
            this.create(attendanceDto);
        }
    }

    @Override
    public List<AttendanceDto> getAttendancesByDate(LocalDate date) {
        return repository.findByDate(date).stream().map(Attendance::toDTO).toList();
    }

    @Override
    public Integer countStudentsByStatusAndDate(Status status, LocalDate date) {
        return repository.findByDateAndStatus(date, status).size();
    }

    @Override
    public void checkRainToJustifyGroup() {
        if (serviceWeatherProvider.isRaining()) {
            LocalDate today = LocalDate.now();
            Justification justificationEnum = Justification.RAIN;
            existAnyAttendance(today);
            saveAttendaceEnabledStudent(today, justificationEnum, Status.EXCUSED);
        }
        else {
            throw new NotFoundException("The weather API NOT found rain for today");
        }
    }

    private void existAnyAttendance(LocalDate today) {
        if (repository.findByDate(today).size() > 0) {
            // TODO DELETE ALL ???¡ podria ser una posibilidad
            throw new AlreadyExistException("Attendance for date", today.toString());
        }
    }

    private void saveAttendaceEnabledStudent(LocalDate today, Justification justificationEnum, Status status) {
        List<UserInfo> students = studentService.getEnabledStudents();
        for (UserInfo student : students) {
            Attendance attendance = new Attendance();
            attendance.setStudent(student);
            attendance.setStatus(status);
            attendance.setJustification(justificationEnum);
            attendance.setDate(today);
            repository.save(attendance);
        }
    }

    @Override
    @Transactional
    public void deleteByStudentIdAndDate(Long dni, LocalDate date) {
        existAttendaceValidation(dni, date);
        repository.deleteByStudentDniAndDate(dni, date);
    }

    @Override
    public void createAllPresentAttendance(LocalDate date) {
        existAnyAttendance(date);
        saveAttendaceEnabledStudent(date, null, Status.PRESENT);
    }

    private Optional<Attendance> existAttendaceValidation(Long dni, LocalDate date) {
        return Optional.ofNullable(repository.findByStudentDniAndDate(dni, date)
                .orElseThrow(() -> new NotFoundException(dni, "Attendance for date " + date + " & student dni")));
    }

}