package com.pragma.users.api.handler;

import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.api.dto.response.UserResponse;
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

    public UserResponse saveOwnerUser(CreateOwnerUserRequest createOwnerUserRequest) {
        User user = ownerUserRequestMapper.toUser(createOwnerUserRequest);
        userUseCase.createOwnerUser(user);
        Role role = roleUseCase.getById(user.getIdRole());
        return userResponseMapper.toUserResponse(user, role);
    }

    public void validateUserOwnerExist(Long id) {
        userUseCase.validateUserOwnerExist(id);
    }
}
