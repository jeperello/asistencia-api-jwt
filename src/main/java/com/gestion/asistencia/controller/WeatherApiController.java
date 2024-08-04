package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.dto.WeatherDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.enums.Justification;
import com.gestion.asistencia.provider.WeatherApiProvider;
import com.gestion.asistencia.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/weather")
@Tag(name = "Weather Api")
class WeatherApiController {
    @Autowired
    WeatherApiProvider providerService;

    @GetMapping()
    ResponseEntity<WeatherDto> get() {
        return new ResponseEntity<>(providerService.getWeather(), HttpStatus.OK);
    }

    @GetMapping("isRaining")
    ResponseEntity<Boolean> getIsRainWeather() {
        return new ResponseEntity<>(providerService.isRaining(), HttpStatus.OK);
    }
}