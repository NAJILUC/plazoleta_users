package com.pragma.users.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "app.admin")
public class AdminProperties {

    private String firstName;
    private String lastName;
    private String documentNumber;
    private String cellphone;
    private LocalDate birthDate;
    private String email;
    private String password;
}