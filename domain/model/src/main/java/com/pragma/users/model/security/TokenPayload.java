package com.pragma.users.model.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder(toBuilder = true)
public class TokenPayload {

    private final Long userId;
    private final String email;
    private final String role;
}
