package com.pragma.users.api.mapper.response;

import com.pragma.users.api.dto.response.ClientUserResponse;
import com.pragma.users.api.dto.response.UserResponse;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface UserResponseMapper {

    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "roleResponse.name", source = "role.name")
    @Mapping(target = "roleResponse.id", source = "role.id")
    UserResponse toUserResponse(User user, Role role);

    ClientUserResponse toClientUserResponse(User user);
}
