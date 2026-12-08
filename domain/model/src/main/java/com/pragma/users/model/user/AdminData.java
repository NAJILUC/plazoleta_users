package com.pragma.users.model.user;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class AdminData {
    private final String firstName;
    private final String lastName;
    private final String documentNumber;
    private final String cellphone;
    private final LocalDate birthDate;
    private final String email;
    private final String password;
}
