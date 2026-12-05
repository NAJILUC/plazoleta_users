package com.pragma.users.usecase.user;

import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public void createUser(User user) {

        roleRepository.validateRoleExist(user.getRoleId());
        userRepository.save(user);
    }
}
