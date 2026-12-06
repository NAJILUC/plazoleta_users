package com.pragma.users.usecase.user;

import com.pragma.users.model.exceptions.RoleNotFoundException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderGateway passwordEncoderGateway;

    public void createUser(User user) {
        // Validate the role
        if (roleRepository.findById(user.getRoleId()) == null) {
            throw new RoleNotFoundException("Invalid role ID: " + user.getRoleId());
        }
        user.setPassword(passwordEncoderGateway.encode(user.getPassword()));
        // Save the user
        userRepository.save(user);
    }
}
