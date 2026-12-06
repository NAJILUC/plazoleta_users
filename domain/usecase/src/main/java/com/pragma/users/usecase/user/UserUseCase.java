package com.pragma.users.usecase.user;

import com.pragma.users.model.exceptions.EmailAlreadyExistException;
import com.pragma.users.model.exceptions.MinorUserException;
import com.pragma.users.model.exceptions.RoleNotFoundException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.RolesEnum;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;


@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderGateway passwordEncoderGateway;

    public User createOwnerUser(User user) {
        // Validate the role
        Role role = roleRepository.findByName(RolesEnum.OWNER.getName());
        if (role == null) {
            throw new RoleNotFoundException("Role not found");
        }
        User userWthEmail = userRepository.findByEmail(user.getEmail());
        if (userWthEmail != null) {
            throw new EmailAlreadyExistException("Email already exists");
        }
        if(user.getBirthDate().isAfter(LocalDate.now().minusYears(18))) {
            throw new MinorUserException("User must be at least 18 years old");
        }
        user.setIdRole(role.getId());
        user.setPassword(passwordEncoderGateway.encode(user.getPassword()));
        // Save the user
        return userRepository.save(user);
    }
}
