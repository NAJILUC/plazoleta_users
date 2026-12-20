package com.pragma.users.api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateUserByIdAndEmailRequest {

    @NotNull
    private Long userId;
    @NotBlank
    @Email
    private String userEmail;
}
