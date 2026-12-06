package com.pragma.users.api.rest;

import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.api.dto.response.UserResponse;
import com.pragma.users.api.handler.UserHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UserController {

    private final UserHandler userHandler;

    @PostMapping
    public ResponseEntity<UserResponse> saveOwnerUser(@Valid @RequestBody CreateOwnerUserRequest createOwnerUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userHandler.saveOwnerUser(createOwnerUserRequest));
    }

}
