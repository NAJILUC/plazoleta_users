package com.pragma.users.api.mapper.request;

import com.pragma.users.api.dto.request.CreateEmployeeUserRequest;
import com.pragma.users.api.dto.request.CreateOwnerUserRequest;
import com.pragma.users.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface EmployeeUserRequestMapper {

    User toUser(CreateEmployeeUserRequest createEmployeeUserRequest);
}
