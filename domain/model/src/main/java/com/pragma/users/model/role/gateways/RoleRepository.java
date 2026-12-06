package com.pragma.users.model.role.gateways;

import com.pragma.users.model.role.Role;

public interface RoleRepository {

    Role findByName(String name);

    Role findById(Long id);
}
