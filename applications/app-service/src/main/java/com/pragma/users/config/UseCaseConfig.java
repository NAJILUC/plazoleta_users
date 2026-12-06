package com.pragma.users.config;

import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.gateways.UserRepository;
import com.pragma.users.usecase.role.RoleUseCase;
import com.pragma.users.usecase.user.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public UserUseCase userUseCase(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoderGateway passwordEncoderGateway) {

        return new UserUseCase(
                userRepository,
                roleRepository,
                passwordEncoderGateway
        );
    }

    @Bean
    public RoleUseCase roleUseCase(RoleRepository roleRepository) {
        return new RoleUseCase(roleRepository);
    }
}
