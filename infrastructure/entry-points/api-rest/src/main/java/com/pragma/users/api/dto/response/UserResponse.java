package com.pragma.users.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String documentNumber;
    private String cellphone;
    private LocalDate birthDate;
    private String email;
    private RoleResponse roleResponse;
}
