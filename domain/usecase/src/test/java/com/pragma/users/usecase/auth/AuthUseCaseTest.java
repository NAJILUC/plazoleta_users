
package com.pragma.users.usecase.auth;

import com.pragma.users.model.exceptions.DomainError;
import com.pragma.users.model.exceptions.DomainException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.RolesEnum;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.security.TokenPayload;
import com.pragma.users.model.security.getaway.TokenProviderGetaway;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthUseCaseTest {

    @Mock
    private TokenProviderGetaway tokenProviderGetaway;

    @Mock
    private PasswordEncoderGateway passwordEncoderGateway;

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private AuthUseCase authUseCase;

    private User user;
    private Role adminRole;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .email("admin@pragma.com")
                .password("encodedPassword")
                .idRole(1L)
                .build();

        adminRole = Role.builder()
                .id(1L)
                .name(RolesEnum.ADMIN.getName())
                .description(RolesEnum.ADMIN.getDescription())
                .build();
    }

    @Test
    void shouldLoginSuccessfully() {
        // Given
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(user);
        when(passwordEncoderGateway.matches("Admin123*", user.getPassword()))
                .thenReturn(true);
        when(roleRepository.findById(adminRole.getId()))
                .thenReturn(adminRole);
        when(tokenProviderGetaway.generateToken(any(TokenPayload.class)))
                .thenReturn("jwt-token");

        // When
        String result = authUseCase.login(user.getEmail(), "Admin123*");

        // Then
        assertNotNull(result);
        assertEquals("jwt-token", result);

        verify(userRepository).findByEmail(user.getEmail());
        verify(passwordEncoderGateway).matches("Admin123*", user.getPassword());
        verify(roleRepository).findById(adminRole.getId());

        verify(tokenProviderGetaway).generateToken(argThat(payload ->
                payload.getUserId().equals(user.getId()) &&
                        payload.getEmail().equals(user.getEmail()) &&
                        payload.getRole().equals(adminRole.getName())
        ));
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {
        // Given
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> authUseCase.login(user.getEmail(), "Admin123*")
        );

        assertEquals(DomainError.INVALID_CREDENTIALS, exception.getError());
        verify(passwordEncoderGateway, never()).matches(anyString(), anyString());
        verifyNoInteractions(roleRepository);
        verifyNoInteractions(tokenProviderGetaway);
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsIncorrect() {
        // Given
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(user);
        when(passwordEncoderGateway.matches("WrongPassword", user.getPassword()))
                .thenReturn(false);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> authUseCase.login(user.getEmail(), "WrongPassword")
        );

        assertEquals(DomainError.INVALID_CREDENTIALS, exception.getError());
        verify(passwordEncoderGateway).matches("WrongPassword", user.getPassword());
        verifyNoInteractions(roleRepository);
        verifyNoInteractions(tokenProviderGetaway);
    }

    @Test
    void shouldThrowExceptionWhenUserRoleDoesNotExist() {
        // Given
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(user);
        when(passwordEncoderGateway.matches("Admin123*", user.getPassword()))
                .thenReturn(true);
        when(roleRepository.findById(user.getIdRole()))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> authUseCase.login(user.getEmail(), "Admin123*")
        );

        assertEquals(DomainError.ROLE_NOT_FOUND, exception.getError());
        verify(roleRepository).findById(user.getIdRole());
        verifyNoInteractions(tokenProviderGetaway);
    }

    @Test
    void shouldNormalizeEmailBeforeSearchingUser() {
        // Given
        when(userRepository.findByEmail("admin@pragma.com"))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> authUseCase.login("  ADMIN@PRAGMA.COM  ", "Admin123*")
        );

        assertEquals(DomainError.INVALID_CREDENTIALS, exception.getError());
        verify(userRepository).findByEmail("admin@pragma.com");
        verifyNoInteractions(passwordEncoderGateway);
        verifyNoInteractions(roleRepository);
        verifyNoInteractions(tokenProviderGetaway);
    }
}
