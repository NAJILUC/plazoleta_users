package com.pragma.users.api.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientUserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String cellphone;
}
