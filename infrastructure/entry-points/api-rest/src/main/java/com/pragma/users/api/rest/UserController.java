package com.pragma.users.api.rest;

import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.api.dto.response.UserResponse;
import com.pragma.users.api.dto.response.common.ErrorResponse;
import com.pragma.users.api.handler.UserHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Create a new owner user")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Owner user created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<UserResponse> saveOwnerUser(@Valid @RequestBody CreateOwnerUserRequest createOwnerUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userHandler.saveOwnerUser(createOwnerUserRequest));
    }

}
