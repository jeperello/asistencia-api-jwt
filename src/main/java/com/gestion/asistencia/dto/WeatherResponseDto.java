package com.gestion.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherResponseDto {
    private Object coord;
    private ArrayList<WeatherDto> weather;
    private String base;
    private Object main;
    private Long visibility;
    private Object wind;
    private Object clouds;
    private Long dt;
    private Object sys;
    private String timezone;
    private Long id;
    private String name;
    private Long cod;
}
