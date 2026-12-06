package com.pragma.users.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "usuarios",
        indexes = {
                @Index(
                        name = "idx_users_email",
                        columnList = "email",
                        unique = true
                )
        })
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false)
    private String firstName;
    @Column(name = "apellido", nullable = false)
    private String lastName;
    @Column(name = "numero_documento", nullable = false)
    private String documentNumber;
    @Column(name = "celular", nullable = false, length = 13)
    private String cellphone;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate birthDate;
    @Column(name = "correo", nullable = false, unique = true)
    private String email;
    @Column(name = "clave", nullable = false)
    private String password;

    @Column(name = "id_rol", nullable = false)
    private Long idRole;
}
