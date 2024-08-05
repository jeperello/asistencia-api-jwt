package com.gestion.asistencia.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(Long id, String modelName) {
        super("Could not find "+modelName+ " "+ id);
    }

    public NotFoundException(String message) {
        super(message);
    }
}