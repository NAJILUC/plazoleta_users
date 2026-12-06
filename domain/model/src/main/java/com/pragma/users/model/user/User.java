package com.pragma.users.model.user;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {

    private Long id;
    private String firstName;
    private String lastName;
    private String documentNumber;
    private String cellphone;
    private LocalDate birthDate;
    private String email;
    private String password;
    private Long idRole;
}
