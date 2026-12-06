package com.pragma.users.api.mapper.response;

import com.pragma.users.api.dto.response.RoleResponse;
import com.pragma.users.model.role.Role;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface RoleResponseMapper {

    RoleResponse toRoleResponse(Role role);
}
