package com.pragma.users.api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateEmployeeUserRequest {

    @NotBlank(message = "Campo obligatorio")
    private String firstName;
    @NotBlank(message = "Campo obligatorio")
    private String lastName;
    @NotBlank(message = "Campo obligatorio")
    @Pattern(
            regexp = "^[0-9]+$",
            message = "Solo permite valores numericos")
    private String documentNumber;
    @NotBlank(message = "Campo obligatorio")
    @Size(max = 13, message = "Maximo 13 caracteres incluido el +")
    @Pattern(
            regexp = "^\\+?[0-9]+$",
            message = "Solo permite valores numericos y el signo + al inicio"
    )
    private String cellphone;
    private LocalDate birthDate;
    @NotBlank(message = "Campo obligatorio")
    @Email
    private String email;
    @NotBlank(message = "Campo obligatorio")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9\\s]).{8,}$",
            message = "La contraseña debe tener minimo 8 caracteres, una mayuscula, un numero y un caracter especial"
    )
    private String password;
}
