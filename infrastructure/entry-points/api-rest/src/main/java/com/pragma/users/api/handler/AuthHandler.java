package com.pragma.users.api.handler;

import com.pragma.users.api.dto.request.LoginRequest;
import com.pragma.users.api.dto.response.LoginResponse;
import com.pragma.users.usecase.auth.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthHandler {

    private final AuthUseCase authUseCase;

    public LoginResponse login(LoginRequest loginRequest) {
        String token = authUseCase.login(loginRequest.getEmail(), loginRequest.getPassword());

        return new LoginResponse(token);
    }
}
