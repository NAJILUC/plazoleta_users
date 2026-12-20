package com.pragma.users.api.rest;

import com.pragma.users.api.dto.request.CreateClientUserRequest;
import com.pragma.users.api.dto.request.CreateEmployeeUserRequest;
import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.api.dto.request.ValidateUserByIdAndEmailRequest;
import com.pragma.users.api.dto.response.ClientUserResponse;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UserController {

    private final UserHandler userHandler;

    @Operation(summary = "Validate if an owner user exists by ID")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "User is an owner"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "User is not an owner"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found"
            )
    })
    @GetMapping("{id}/validate-owner")
    @PreAuthorize("hasRole('Administrador')")
    public ResponseEntity<Void> validateUserOwnerExist(@PathVariable("id") Long id) {
        userHandler.validateUserOwnerExist(id);
        return ResponseEntity.noContent().build();
    }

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
    @PostMapping("/owner")
    @PreAuthorize("hasRole('Administrador')")
    public ResponseEntity<UserResponse> saveOwnerUser(@Valid @RequestBody CreateOwnerUserRequest createOwnerUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userHandler.saveOwnerUser(createOwnerUserRequest));
    }

    @Operation(summary = "Create a new employee user")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Employee user created successfully",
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
    @PostMapping("/employee")
    @PreAuthorize("hasRole('Propietario')")
    public ResponseEntity<UserResponse> saveEmployeeUser(@Valid @RequestBody CreateEmployeeUserRequest createEmployeeUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userHandler.saveEmployeeUser(createEmployeeUserRequest));
    }

    @Operation(summary = "Create a new client user")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Client user created successfully",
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
    @PostMapping("/client")
    public ResponseEntity<UserResponse> saveClientUser(@Valid @RequestBody CreateClientUserRequest createClientUserRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userHandler.saveClientUser(createClientUserRequest));
    }

    @Operation(summary = "Get client basic data")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "client user data"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "User is not an client"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found"
            )
    })
    @GetMapping("{id}/client")
    @PreAuthorize("hasRole('Empleado')")
    public ResponseEntity<ClientUserResponse> getClientData(@PathVariable("id") Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userHandler.getClientInfo(id));
    }

    @Operation(summary = "Get client basic data")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "client user data"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "User is not an client"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found"
            )
    })
    @GetMapping("/client-logged")
    @PreAuthorize("hasRole('Cliente')")
    public ResponseEntity<ClientUserResponse> getClientLoggedData(@AuthenticationPrincipal Jwt jwt) {
        Long userLoggedId = jwt.getClaim("userId");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userHandler.getClientLoggedInfo(userLoggedId));
    }

    @Operation(summary = "Validate user by id and email")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Correct user"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Id and email not match"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found"
            )
    })
    @PostMapping("/validate-user")
    public ResponseEntity<Void> validateUserByIdAndEmail(@Valid @RequestBody ValidateUserByIdAndEmailRequest validateUserByIdAndEmailRequest) {
        userHandler.validateUserByIdAndEmail(validateUserByIdAndEmailRequest);
        return ResponseEntity.noContent().build();
    }

}
