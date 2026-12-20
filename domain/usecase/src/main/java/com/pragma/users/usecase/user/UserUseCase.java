package com.pragma.users.usecase.user;

import com.pragma.users.model.constants.ValidationsConstants;
import com.pragma.users.model.exceptions.DomainError;
import com.pragma.users.model.exceptions.DomainException;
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
        Role role = roleRepository.findByName(RolesEnum.OWNER.getName());
        validateUserAge(user);
        return createUser(user, role);
    }

    private void validateUserAge(User user){
        if (user.getBirthDate().isAfter(LocalDate.now().minusYears(ValidationsConstants.MINIMUM_OWNER_AGE))) {
            throw new DomainException(DomainError.MINOR_USER);
        }
    }

    private void validateUserFields(User user) {
        User userExist = userRepository.findByEmail(user.getEmail());
        if (userExist != null) {
            throw new DomainException(DomainError.EMAIL_ALREADY_EXIST);
        }
        userExist = userRepository.findByDocumentNumber(user.getDocumentNumber());
        if (userExist != null) {
            throw new DomainException(DomainError.DOCUMENT_NUMBER_ALREADY_EXIST);
        }
    }

    public void validateUserOwnerExist(Long id) {
        User userExist = userRepository.findById(id);
        if (userExist == null) {
            throw new DomainException(DomainError.USER_NOT_FOUND);
        }
        Role role = roleRepository.findById(userExist.getIdRole());
        if (role == null || !RolesEnum.OWNER.getName().equals(role.getName())) {
            throw new DomainException(DomainError.USER_IS_NOT_OWNER);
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
            throw new DomainException(DomainError.ROLE_NOT_FOUND);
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

    public User findClientData(Long id) {
        return findUserWithRole(id);
    }

    public User findClientLoggedData(Long userLoggedId){
        return findUserWithRole(userLoggedId);
    }

    private User findUserWithRole(Long userLoggedId) {
        User user = userRepository.findById(userLoggedId);
        if (user == null) {
            throw new DomainException(DomainError.USER_NOT_FOUND);
        }
        Role role = roleRepository.findById(user.getIdRole());
        if (role == null || !RolesEnum.CLIENT.getName().equals(role.getName())) {
            throw new DomainException(DomainError.USER_IS_NOT_CLIENT);
        }
        return user;
    }

    public void validateUserByIdAndEmail(Long userId, String userEmail){
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new DomainException(DomainError.USER_NOT_FOUND);
        }
        if(!user.getEmail().equalsIgnoreCase(userEmail)){
            throw new DomainException(DomainError.INVALID_USER_ID_AND_EMAIL);
        }
    }

}
