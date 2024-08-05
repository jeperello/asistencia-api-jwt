package com.gestion.asistencia.exception;

public class EnumNotFoundException extends RuntimeException {
    public EnumNotFoundException(String message) {
        super(message);
    }
}