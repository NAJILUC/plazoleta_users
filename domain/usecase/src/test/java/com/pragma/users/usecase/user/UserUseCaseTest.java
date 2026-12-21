package com.pragma.users.usecase.user;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserUseCaseTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private RoleRepository roleRepository;
    @Mock
    private PasswordEncoderGateway passwordEncoderGateway;
    @Mock
    private PlazoletaGetaway plazoletaGetaway;

    @InjectMocks
    private UserUseCase userUseCase;

    private User user;
    private Role ownerRole;
    private Role employeeRole;
    private Role clientRole;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .firstName("Paco")
                .lastName("Sanchez")
                .documentNumber("123456789")
                .cellphone("3001234567")
                .birthDate(LocalDate.now().minusYears(25))
                .email("paco@email.com")
                .password("123456")
                .build();

        ownerRole = Role.builder()
                .id(2L)
                .name(RolesEnum.OWNER.getName())
                .description(RolesEnum.OWNER.getDescription())
                .build();

        employeeRole = Role.builder()
                .id(3L)
                .name(RolesEnum.EMPLOYEE.getName())
                .description(RolesEnum.EMPLOYEE.getDescription())
                .build();
        clientRole = Role.builder()
                .id(4L)
                .name(RolesEnum.CLIENT.getName())
                .description(RolesEnum.CLIENT.getDescription())
                .build();
    }

    @Test
    void shouldCreateOwnerUserSuccessfully() {
        // Given
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(ownerRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode("123456"))
                .thenReturn("encoded-password");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User result = userUseCase.createOwnerUser(user);

        // Then
        assertNotNull(result);
        assertEquals(ownerRole.getId(), result.getIdRole());
        assertEquals("encoded-password", result.getPassword());
        verify(roleRepository).findByName(RolesEnum.OWNER.getName());
        verify(userRepository).findByEmail("paco@email.com");
        verify(userRepository).findByDocumentNumber("123456789");
        verify(passwordEncoderGateway).encode("123456");
        verify(userRepository).save(user);
    }

    @Test
    void shouldThrowExceptionWhenOwnerRoleDoesNotExist() {
        // Given
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createOwnerUser(user)
        );

        assertEquals(DomainError.ROLE_NOT_FOUND, exception.getError());
        verify(userRepository, never()).findByEmail(anyString());
        verify(userRepository, never()).findByDocumentNumber(anyString());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // Given
        User existingUser = User.builder()
                .id(2L)
                .email("paco@email.com")
                .build();
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(ownerRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(existingUser);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createOwnerUser(user)
        );
        assertEquals(DomainError.EMAIL_ALREADY_EXIST, exception.getError());
        verify(userRepository, never()).findByDocumentNumber(anyString());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenUserIsMinor() {
        // Given
        user.setBirthDate(LocalDate.now().minusYears(18).plusDays(1));

        // When
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createOwnerUser(user)
        );

        // Then
        assertEquals(DomainError.MINOR_USER, exception.getError());

        verify(roleRepository, never()).findByName(anyString());
        verify(userRepository, never()).findByEmail(anyString());
        verify(userRepository, never()).findByDocumentNumber(anyString());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldAllowUserWhoIsExactly18YearsOld() {
        // Given
        user.setBirthDate(LocalDate.now().minusYears(18));
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(ownerRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode("123456"))
                .thenReturn("encoded-password");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User result = userUseCase.createOwnerUser(user);

        // Then
        assertNotNull(result);
        assertEquals(ownerRole.getId(), result.getIdRole());
        verify(userRepository).save(user);
    }

    @Test
    void shouldNormalizeEmail() {
        // Given
        user.setEmail("  PACO@EMAIL.COM  ");
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(ownerRole);
        when(userRepository.findByEmail("paco@email.com"))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode("123456"))
                .thenReturn("encoded-password");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User result = userUseCase.createOwnerUser(user);

        // Then
        assertEquals("paco@email.com", result.getEmail());
        verify(userRepository).findByEmail("paco@email.com");
        verify(userRepository).save(user);
    }

    @Test
    void shouldThrowExceptionWhenDocumentNumberAlreadyExists() {
        // Given
        User existingUser = User.builder()
                .id(2L)
                .documentNumber("123456789")
                .build();
        when(roleRepository.findByName(RolesEnum.OWNER.getName()))
                .thenReturn(ownerRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(existingUser);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createOwnerUser(user)
        );
        assertEquals(DomainError.DOCUMENT_NUMBER_ALREADY_EXIST, exception.getError());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldValidateUserOwnerExistSuccessfully() {
        // Given
        user.setId(1L);
        user.setIdRole(ownerRole.getId());
        when(userRepository.findById(1L)).thenReturn(user);
        when(roleRepository.findById(ownerRole.getId())).thenReturn(ownerRole);

        // When & Then
        assertDoesNotThrow(() -> userUseCase.validateUserOwnerExist(1L));
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {
        // Given
        when(userRepository.findById(1L)).thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.validateUserOwnerExist(1L)
        );

        assertEquals(DomainError.USER_NOT_FOUND, exception.getError());
    }

    @Test
    void shouldThrowExceptionWhenUserIsNotOwner() {
        // Given
        user.setId(1L);
        user.setIdRole(3L);
        when(userRepository.findById(1L)).thenReturn(user);
        when(roleRepository.findById(3L)).thenReturn(Role.builder().id(3L).name("Empleado").build());

        // When & Then
        assertThrows(
                DomainException.class,
                () -> userUseCase.validateUserOwnerExist(1L)
        );
    }

    @Test
    void shouldCreateEmployeeUserSuccessfully() {
        // Given
        when(roleRepository.findByName(RolesEnum.EMPLOYEE.getName()))
                .thenReturn(employeeRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode(user.getPassword()))
                .thenReturn("encoded-password");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User savedUser = invocation.getArgument(0);
                    savedUser.setId(25L);
                    return savedUser;
                });
        // When
        User result = userUseCase.createEmployeeUser(user);

        // Then
        assertNotNull(result);
        assertEquals(25L, result.getId());
        assertEquals(employeeRole.getId(), result.getIdRole());
        assertEquals("encoded-password", result.getPassword());
        verify(roleRepository).findByName(RolesEnum.EMPLOYEE.getName());
        verify(userRepository).findByEmail("paco@email.com");
        verify(userRepository).findByDocumentNumber("123456789");
        verify(passwordEncoderGateway).encode("123456");
        verify(userRepository).save(user);
        verify(plazoletaGetaway).createEmployee(
                argThat(association -> association.getEmployeeId().equals(25L))
        );
        verify(userRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeRoleDoesNotExist() {
        // Given
        when(roleRepository.findByName(RolesEnum.EMPLOYEE.getName()))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createEmployeeUser(user)
        );

        assertEquals(DomainError.ROLE_NOT_FOUND, exception.getError());
        verify(userRepository, never()).findByEmail(anyString());
        verify(userRepository, never()).findByDocumentNumber(anyString());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
        verify(plazoletaGetaway, never()).createEmployee(any(EmployeeRestaurantAssociation.class));
    }

    @Test
    void shouldCreateClientUserSuccessfully() {
        // Given
        when(roleRepository.findByName(RolesEnum.CLIENT.getName()))
                .thenReturn(clientRole);
        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(null);
        when(userRepository.findByDocumentNumber(user.getDocumentNumber()))
                .thenReturn(null);
        when(passwordEncoderGateway.encode(user.getPassword()))
                .thenReturn("encoded-password");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User result = userUseCase.createClientUser(user);

        // Then
        assertNotNull(result);
        assertEquals(clientRole.getId(), result.getIdRole());
        assertEquals("encoded-password", result.getPassword());
        assertEquals("paco@email.com", result.getEmail());

        verify(roleRepository).findByName(RolesEnum.CLIENT.getName());
        verify(userRepository).findByEmail("paco@email.com");
        verify(userRepository).findByDocumentNumber("123456789");
        verify(passwordEncoderGateway).encode("123456");
        verify(userRepository).save(user);

        verify(plazoletaGetaway, never())
                .createEmployee(any(EmployeeRestaurantAssociation.class));
    }

    @Test
    void shouldThrowExceptionWhenClientRoleDoesNotExist() {
        // Given
        when(roleRepository.findByName(RolesEnum.CLIENT.getName()))
                .thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.createClientUser(user)
        );

        assertEquals(DomainError.ROLE_NOT_FOUND, exception.getError());
        verify(roleRepository).findByName(RolesEnum.CLIENT.getName());

        verify(userRepository, never()).findByEmail(anyString());
        verify(userRepository, never()).findByDocumentNumber(anyString());
        verify(passwordEncoderGateway, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));

        verify(plazoletaGetaway, never())
                .createEmployee(any(EmployeeRestaurantAssociation.class));
    }



    @Test
    void shouldValidateUserClientExistSuccessfully() {
        // Given
        user.setId(1L);
        user.setIdRole(clientRole.getId());
        when(userRepository.findById(1L)).thenReturn(user);
        when(roleRepository.findById(clientRole.getId())).thenReturn(clientRole);

        // When
        User result = userUseCase.findClientData(1L);

        // & Then
        assertNotNull(result);
        assertEquals(clientRole.getId(), result.getIdRole());
        verify(roleRepository).findById(clientRole.getId());
    }

    @Test
    void shouldThrowExceptionWhenClientUserDoesNotExist() {
        // Given
        when(userRepository.findById(1L)).thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.findClientData(1L)
        );

        assertEquals(DomainError.USER_NOT_FOUND, exception.getError());
    }

    @Test
    void shouldReturnUserEvenWhenRoleIsNotClient() {
        // Given
        user.setId(1L);
        user.setIdRole(4L);
        Role employeeRole = Role.builder()
                .id(3L)
                .name("Empleado")
                .build();
        when(userRepository.findById(1L)).thenReturn(user);
        when(roleRepository.findById(4L)).thenReturn(employeeRole);

        // When
        User result = userUseCase.findClientData(1L);

        // Then
        assertNotNull(result);
        assertEquals(user, result);
        verify(userRepository).findById(1L);
        verify(roleRepository).findById(4L);
    }


    @Test
    void shouldValidateUserByIdAndEmailSuccessfully() {
        // Given
        user.setId(1L);
        user.setEmail("paco@email.com");
        when(userRepository.findById(1L)).thenReturn(user);

        // When & Then
        assertDoesNotThrow(() ->
                userUseCase.validateUserByIdAndEmail(1L, "PACO@EMAIL.COM")
        );

        verify(userRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExistByIdAndEmail() {
        // Given
        when(userRepository.findById(1L)).thenReturn(null);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.validateUserByIdAndEmail(1L, "paco@email.com")
        );

        assertEquals(DomainError.USER_NOT_FOUND, exception.getError());
        verify(userRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenEmailDoesNotBelongToUserId() {
        // Given
        user.setId(1L);
        user.setEmail("paco@email.com");
        when(userRepository.findById(1L)).thenReturn(user);

        // When & Then
        DomainException exception = assertThrows(
                DomainException.class,
                () -> userUseCase.validateUserByIdAndEmail(1L, "otro@email.com")
        );

        assertEquals(DomainError.INVALID_USER_ID_AND_EMAIL, exception.getError());
        verify(userRepository).findById(1L);
    }


}