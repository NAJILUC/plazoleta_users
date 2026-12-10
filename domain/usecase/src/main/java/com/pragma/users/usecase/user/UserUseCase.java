package com.pragma.users.usecase.user;

import com.pragma.users.model.exceptions.*;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.plazoleta.EmployeeRestaurantAssociation;
import com.pragma.users.model.plazoleta.getaways.PlazoletaGetaway;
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
    private final PlazoletaGetaway plazoletaGetaway;

    public User createOwnerUser(User user) {
        // Validate the role
        Role role = roleRepository.findByName(RolesEnum.OWNER.getName());
        if (user.getBirthDate().isAfter(LocalDate.now().minusYears(18))) {
            throw new MinorUserException("User must be at least 18 years old");
        }
        return createUser(user, role);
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

    public User createEmployeeUser(User user) {
        Role role = roleRepository.findByName(RolesEnum.EMPLOYEE.getName());
        user = createUser(user, role);
        try {
            EmployeeRestaurantAssociation employeeRestaurantAssociation = new EmployeeRestaurantAssociation(user.getId());
            plazoletaGetaway.createEmployee(employeeRestaurantAssociation);
        }catch (RuntimeException exception){
            userRepository.deleteById(user.getId());
            throw exception;
        }
        return user;
    }

    private User createUser(User user, Role role) {
        if (role == null) {
            throw new RoleNotFoundException("Role not found");
        }
        user.setEmail(user.getEmail().trim().toLowerCase(Locale.ROOT));
        validateUserFields(user);
        user.setIdRole(role.getId());
        user.setPassword(passwordEncoderGateway.encode(user.getPassword()));
        return userRepository.save(user);

    }

    public User createClientUser(User user) {
        Role role = roleRepository.findByName(RolesEnum.CLIENT.getName());
        return createUser(user, role);
    }
}
