package com.pragma.users.api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClientUserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String cellphone;
    private String email;
}
