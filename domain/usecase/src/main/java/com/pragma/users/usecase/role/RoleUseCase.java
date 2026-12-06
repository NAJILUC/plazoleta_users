package com.pragma.users.usecase.role;

import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.gateways.RoleRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RoleUseCase {

    private final RoleRepository roleRepository;

    public Role getById(Long id) {
        return roleRepository.findById(id);
    }
}
