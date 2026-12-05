package com.pragma.users.model.role.gateways;

import com.pragma.users.model.role.Role;

public interface RoleRepository {

    Role findById(Long id);
}
