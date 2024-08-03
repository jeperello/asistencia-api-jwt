package com.gestion.asistencia.enums;

public enum Roles {
    ROLE_ADMIN("ROLE_ADMIN"),
    ROLE_STUDENT("ROLE_STUDENT"),
    ROLE_TEACHER("ROLE_TEACHER"),
    ROLE_PRECEPTOR("ROLE_PRECEPTOR");
    private String value;

    private Roles(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
