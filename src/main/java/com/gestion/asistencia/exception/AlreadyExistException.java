package com.gestion.asistencia.exception;

public class AlreadyExistException extends RuntimeException {
    public AlreadyExistException(String modelName, String name) {
        super("The "+modelName+ " " +name+ " already exist. ");
    }

    public AlreadyExistException(String message) {
        super(message);
    }
}