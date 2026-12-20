package com.pragma.users.api.handler;

import com.pragma.users.api.dto.request.CreateClientUserRequest;
import com.pragma.users.api.dto.request.CreateEmployeeUserRequest;
import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.api.dto.request.ValidateUserByIdAndEmailRequest;
import com.pragma.users.api.dto.response.ClientUserResponse;
import com.pragma.users.api.dto.response.UserResponse;
import com.pragma.users.api.mapper.request.ClientUserRequestMapper;
import com.pragma.users.api.mapper.request.EmployeeUserRequestMapper;
import com.pragma.users.api.mapper.request.OwnerUserRequestMapper;
import com.pragma.users.api.mapper.response.UserResponseMapper;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.user.User;
import com.pragma.users.usecase.role.RoleUseCase;
import com.pragma.users.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserHandler {

    private final UserUseCase userUseCase;
    private final RoleUseCase roleUseCase;
    private final OwnerUserRequestMapper ownerUserRequestMapper;
    private final UserResponseMapper userResponseMapper;
    private final EmployeeUserRequestMapper employeeUserRequestMapper;
    private final ClientUserRequestMapper clientUserRequestMapper;

    public UserResponse saveOwnerUser(CreateOwnerUserRequest createOwnerUserRequest) {
        User user = ownerUserRequestMapper.toUser(createOwnerUserRequest);
        user = userUseCase.createOwnerUser(user);
        Role role = roleUseCase.getById(user.getIdRole());
        return userResponseMapper.toUserResponse(user, role);
    }

    public void validateUserOwnerExist(Long id) {
        userUseCase.validateUserOwnerExist(id);
    }

    public UserResponse saveEmployeeUser(CreateEmployeeUserRequest createEmployeeUserRequest) {
        User user = employeeUserRequestMapper.toUser(createEmployeeUserRequest);
        user = userUseCase.createEmployeeUser(user);
        Role role = roleUseCase.getById(user.getIdRole());
        return userResponseMapper.toUserResponse(user, role);
    }

    public UserResponse saveClientUser(CreateClientUserRequest createClientUserRequest) {
        User user = clientUserRequestMapper.toUser(createClientUserRequest);
        user = userUseCase.createClientUser(user);
        Role role = roleUseCase.getById(user.getIdRole());
        return userResponseMapper.toUserResponse(user, role);
    }

    public ClientUserResponse getClientInfo(Long id) {
        User user = userUseCase.findClientData(id);
        return userResponseMapper.toClientUserResponse(user);
    }

    public ClientUserResponse getClientLoggedInfo(Long userLoggedId) {
        User user = userUseCase.findClientLoggedData(userLoggedId);
        return userResponseMapper.toClientUserResponse(user);
    }

    public void validateUserByIdAndEmail(ValidateUserByIdAndEmailRequest validateUserByIdAndEmailRequest) {
        userUseCase.validateUserByIdAndEmail(validateUserByIdAndEmailRequest.getUserId(),
                validateUserByIdAndEmailRequest.getUserEmail());
    }
}
