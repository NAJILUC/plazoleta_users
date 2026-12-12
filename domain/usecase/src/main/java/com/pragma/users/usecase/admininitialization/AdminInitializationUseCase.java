package com.pragma.users.usecase.admininitialization;

import com.pragma.users.model.exceptions.DomainError;
import com.pragma.users.model.exceptions.DomainException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.RolesEnum;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.AdminData;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AdminInitializationUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderGateway passwordEncoderGateway;

    public void initializeAdmin(AdminData adminData) {

        Role adminRole = roleRepository.findByName(
                RolesEnum.ADMIN.getName()
        );

        if (adminRole == null) {
            throw new DomainException(DomainError.BAD_ADMIN_USER_INITIALIZER);
        }

        User existingAdmin = userRepository.findByEmail(adminData.getEmail());

        if (existingAdmin != null) {
            if(!adminRole.getId().equals(existingAdmin.getIdRole())){
                throw new DomainException(DomainError.BAD_ADMIN_USER_INITIALIZER);
            }
            return;
        }

        User admin = User.builder()
                .firstName(adminData.getFirstName())
                .lastName(adminData.getLastName())
                .documentNumber(adminData.getDocumentNumber())
                .cellphone(adminData.getCellphone())
                .birthDate(adminData.getBirthDate())
                .email(adminData.getEmail())
                .password(passwordEncoderGateway.encode(adminData.getPassword()))
                .idRole(adminRole.getId())
                .build();

        userRepository.save(admin);
    }
}