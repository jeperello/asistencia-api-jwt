package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.dto.AttendanceUpdateDto;
import com.gestion.asistencia.enums.Status;
import com.gestion.asistencia.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/attendance")
@Tag(name = "Attendance", description = "Attendance API")
class AttendanceController {
    @Autowired
    AttendanceService service;

    @GetMapping()
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Get all Attendances created")
    ResponseEntity<List<AttendanceDto>> all() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @PostMapping()
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Create a single Attendance")
    ResponseEntity<AttendanceDto> create(@RequestBody AttendanceDto attendance) {
        service.create(attendance);
        return new ResponseEntity<>(attendance, HttpStatus.CREATED);
    }

    @GetMapping("/student/{dni}")
    @Operation(summary = "Get All of the Attendance of the Student", description = "Get attendance by student dni")
    @Parameters({@Parameter(name = "dni", description = "Student dni", required = true)})
    public ResponseEntity<?> getAttendanceByStudentId(@PathVariable Long dni) {
        return ResponseEntity.ok(service.getAllAttendancesByStudentId(dni));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Update a single Attendance", description = "Update a single Attendance by student dni and date")
    ResponseEntity<AttendanceUpdateDto> update(@RequestBody AttendanceUpdateDto attendance) {
        service.update(attendance);
        return new ResponseEntity<>(attendance, HttpStatus.OK);
    }

    // TODO podria agregar date optional tambien aca
    //justify group attendance
    @PostMapping("/enabled/justifyAll")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Justify all Attendances to enabled students", description = "Send some justification value like: RAIN, SICK, PAPERWORK, DOCTOR")
    ResponseEntity<String> justifyGroupAttendance(@RequestBody String justification) {
        service.justifyEnableGroupAttendances(justification);
        return new ResponseEntity<>("justify Group Attendance added.", HttpStatus.CREATED);
    }

    @PostMapping("/enabled/justifyAll/CheckRain")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Justify all Attendances to enabled students if the weather api return rain")
    ResponseEntity<String> justifyCheckRain() {
        service.checkRainToJustifyGroup();
        return new ResponseEntity<>("justify Group Attendance added.", HttpStatus.CREATED);
    }

    @PostMapping("/attendanceList")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Create Attendance by List", description = "Send a list of the Attendances")
    ResponseEntity<String> attendanceGroup(@RequestBody List<AttendanceDto> attendanceList) {
        service.createAttendanceGroup(attendanceList);
        return new ResponseEntity<>("Attendances created.", HttpStatus.CREATED);
    }

    @GetMapping("/date/{date}")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Get Attendance by Date", description = "Get All of the Attendances")
    @Parameters({@Parameter(name = "date", description = "Date", required = true)})
    public ResponseEntity<?> getAttendanceByDate(@PathVariable LocalDate date) {
        return new ResponseEntity<>(service.getAttendancesByDate(date), HttpStatus.OK);
    }

    @GetMapping("/status/{status}/date/{date}")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Get the total count of attendance by Status and Date", description = "Get All of the Attendances count")
    @Parameters({@Parameter(name = "status", description = "Status", required = true), @Parameter(name = "date", description = "Date", required = true)})
    public ResponseEntity<?> getAttendanceByStatusAndDate(@PathVariable Status status, @RequestParam LocalDate date) {
        return ResponseEntity.ok(service.countStudentsByStatusAndDate(status,  date));
    }

    @DeleteMapping("/student/{dni}/date/{date}")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Delete a single Attendance", description = "Delete a single Attendance by student dni and date")
    @Parameters({@Parameter(name = "dni", description = "Student dni", required = true), @Parameter(name = "date", description = "Date", required = true)})
    public ResponseEntity<?> delete(@PathVariable Long dni, @RequestParam LocalDate date) {
        service.deleteByStudentIdAndDate(dni, date);
        return new ResponseEntity<>("The attendance was succefully deleted.", HttpStatus.OK);
    }

    @PostMapping("/enabled/allPresent/date/{date}")
    @PreAuthorize("hasAnyRole('PRECEPTOR', 'TEACHER')")
    @Operation(summary = "Create Attendances to enabled students as all present")
    ResponseEntity<String> allPresentAttendance(@RequestParam LocalDate date) {
        service.createAllPresentAttendance(date);
        return new ResponseEntity<>("Attendance " +
                "all students were saved as present.", HttpStatus.CREATED);
    }
}