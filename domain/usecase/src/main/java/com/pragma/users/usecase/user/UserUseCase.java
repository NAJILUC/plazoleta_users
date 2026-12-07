package com.pragma.users.usecase.user;

import com.pragma.users.model.exceptions.*;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.RolesEnum;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.Locale;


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
        user.setEmail(user.getEmail().trim().toLowerCase(Locale.ROOT));
        validateUserFields(user);
        user.setIdRole(role.getId());
        user.setPassword(passwordEncoderGateway.encode(user.getPassword()));
        // Save the user
        return userRepository.save(user);
    }

    private void validateUserFields(User user) {
        User userExist = userRepository.findByEmail(user.getEmail());
        if (userExist != null) {
            throw new EmailAlreadyExistException("Email already exists");
        }
        userExist = userRepository.findByDocumentNumber(user.getDocumentNumber());
        if (userExist != null) {
            throw new DocumentNumberAlreadyExistException("Document number already exists");
        }
        if(user.getBirthDate().isAfter(LocalDate.now().minusYears(18))) {
            throw new MinorUserException("User must be at least 18 years old");
        }
    }

    public void validateUserOwnerExist(Long id) {
        User userExist = userRepository.findById(id);
        if (userExist == null) {
            throw new UserNotFoundException("User not found");
        }
        Role role = roleRepository.findById(userExist.getIdRole());
        if (role == null || !RolesEnum.OWNER.getName().equals(role.getName())) {
            throw new UserIsNotOwnerException("User is not an owner");
        }
    }
}
