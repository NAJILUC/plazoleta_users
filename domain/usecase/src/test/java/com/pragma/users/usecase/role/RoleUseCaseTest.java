package com.pragma.users.usecase.role;

import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.gateways.RoleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoleUseCaseTest {

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private RoleUseCase roleUseCase;

    @Test
    void shouldReturnRoleWhenIdExists() {
        //Given
        Long roleId = 1L;
        Role roleExpected = mock(Role.class);
        when(roleRepository.findById(roleId)).thenReturn(roleExpected);

        //When
        Role result = roleUseCase.getById(roleId);

        //Then
        assertNotNull(result);
        assertSame(roleExpected, result);

        verify(roleRepository).findById(roleId);
    }

    @Test
    void shouldReturnNullWhenRoleDoesNotExist() {
        // Given
        Long roleId = 1L;
        when(roleRepository.findById(roleId))
                .thenReturn(null);

        // When
        Role result = roleUseCase.getById(roleId);

        // Then
        assertNull(result);

        verify(roleRepository).findById(roleId);
    }
}