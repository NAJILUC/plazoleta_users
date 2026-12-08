package com.pragma.users.usecase.admininitialization;

import com.pragma.users.model.exceptions.BadAdminUserInitializerException;
import com.pragma.users.model.exceptions.RoleNotFoundException;
import com.pragma.users.model.password.getaways.PasswordEncoderGateway;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.RolesEnum;
import com.pragma.users.model.role.gateways.RoleRepository;
import com.pragma.users.model.user.AdminData;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminInitializationUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoderGateway passwordEncoderGateway;

    @InjectMocks
    private AdminInitializationUseCase adminInitializationUseCase;

    private AdminData adminData;
    private Role adminRole;

    @BeforeEach
    void setUp() {
        adminData = new AdminData(
                "Admin",
                "Pragma",
                "123456789",
                "+573001234567",
                LocalDate.of(1990, 5, 20),
                "admin@pragma.com",
                "Admin123*"
        );

        adminRole = Role.builder()
                .id(1L)
                .name(RolesEnum.ADMIN.getName())
                .build();
    }

    @Test
    void shouldCreateAdminWhenUserDoesNotExist() {
        // Given
        when(roleRepository.findByName(RolesEnum.ADMIN.getName()))
                .thenReturn(adminRole);
        when(userRepository.findByEmail(adminData.getEmail()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode(adminData.getPassword()))
                .thenReturn("encodedPassword");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        adminInitializationUseCase.initializeAdmin(adminData);

        // Then
        verify(roleRepository).findByName(RolesEnum.ADMIN.getName());
        verify(userRepository).findByEmail(adminData.getEmail());
        verify(passwordEncoderGateway).encode(adminData.getPassword());

        verify(userRepository).save(argThat(savedUser ->
                savedUser.getFirstName().equals(adminData.getFirstName()) &&
                        savedUser.getLastName().equals(adminData.getLastName()) &&
                        savedUser.getDocumentNumber().equals(adminData.getDocumentNumber()) &&
                        savedUser.getCellphone().equals(adminData.getCellphone()) &&
                        savedUser.getBirthDate().equals(adminData.getBirthDate()) &&
                        savedUser.getEmail().equals(adminData.getEmail()) &&
                        savedUser.getPassword().equals("encodedPassword") &&
                        savedUser.getIdRole().equals(adminRole.getId())
        ));
    }

    @Test
    void shouldThrowExceptionWhenAdminRoleDoesNotExist() {
        // Given
        when(roleRepository.findByName(RolesEnum.ADMIN.getName()))
                .thenReturn(null);

        // When & Then
        assertThrows(
                RoleNotFoundException.class,
                () -> adminInitializationUseCase.initializeAdmin(adminData)
        );

        verify(userRepository, never()).findByEmail(anyString());
        verify(userRepository, never()).save(any());
        verifyNoInteractions(passwordEncoderGateway);
    }

    @Test
    void shouldNotCreateAdminWhenUserAlreadyExistsWithAdminRole() {
        // Given
        User existingAdmin = User.builder()
                .email(adminData.getEmail())
                .idRole(adminRole.getId())
                .build();

        when(roleRepository.findByName(RolesEnum.ADMIN.getName()))
                .thenReturn(adminRole);
        when(userRepository.findByEmail(adminData.getEmail()))
                .thenReturn(existingAdmin);

        // When
        adminInitializationUseCase.initializeAdmin(adminData);

        // Then
        verify(userRepository, never()).save(any());
        verifyNoInteractions(passwordEncoderGateway);
    }

    @Test
    void shouldThrowExceptionWhenExistingUserDoesNotHaveAdminRole() {
        // Given
        User existingUser = User.builder()
                .email(adminData.getEmail())
                .idRole(2L)
                .build();

        when(roleRepository.findByName(RolesEnum.ADMIN.getName()))
                .thenReturn(adminRole);
        when(userRepository.findByEmail(adminData.getEmail()))
                .thenReturn(existingUser);

        // When & Then
        assertThrows(
                BadAdminUserInitializerException.class,
                () -> adminInitializationUseCase.initializeAdmin(adminData)
        );

        verify(userRepository, never()).save(any());
        verifyNoInteractions(passwordEncoderGateway);
    }
}