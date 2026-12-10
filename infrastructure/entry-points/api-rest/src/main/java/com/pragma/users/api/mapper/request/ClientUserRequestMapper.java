package com.pragma.users.api.mapper.request;

import com.pragma.users.api.dto.request.CreateClientUserRequest;
import com.pragma.users.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ClientUserRequestMapper {

    User toUser(CreateClientUserRequest createClientUserRequest);
}
