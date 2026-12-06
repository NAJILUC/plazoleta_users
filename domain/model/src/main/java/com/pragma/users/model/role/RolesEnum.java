package com.pragma.users.model.role;

public enum RolesEnum {
    ADMIN("Administrador", "Rol de administrador del sistema"),
    OWNER("Propietario", "Rol de propietario de restaurante"),
    EMPLOYEE("Empleado", "Rol de empleado de restaurante"),
    CLIENT("Cliente", "Rol de cliente del sistema");

    private final String name;
    private final String description;

    RolesEnum(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
