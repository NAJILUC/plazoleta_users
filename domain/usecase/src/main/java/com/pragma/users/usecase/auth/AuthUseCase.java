package com.pragma.users.usecase.auth;

import com.pragma.users.model.exceptions.InvalidCredentialsException;
import com.pragma.users.model.exceptions.RoleNotFoundException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.security.TokenPayload;
import com.pragma.users.model.security.getaway.TokenProviderGetaway;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Locale;

@RequiredArgsConstructor
public class AuthUseCase {

    private final TokenProviderGetaway tokenProviderGetaway;
    private final PasswordEncoderGateway passwordEncoderGateway;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email.trim().toLowerCase(Locale.ROOT));
        if (user == null) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        if (!passwordEncoderGateway.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        Role role = roleRepository.findById(user.getIdRole());
        if (role == null) {
            throw new RoleNotFoundException("Role not found");
        }

        TokenPayload payload = new TokenPayload(
                user.getId(),
                user.getEmail(),
                role.getName()
        );

        return tokenProviderGetaway.generateToken(payload);
    }
}
