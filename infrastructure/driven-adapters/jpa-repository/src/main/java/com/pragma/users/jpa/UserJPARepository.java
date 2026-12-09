package com.pragma.users.jpa;

import com.pragma.users.jpa.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.List;
import java.util.Optional;

public interface UserJPARepository extends CrudRepository<UserEntity, Long>, QueryByExampleExecutor<UserEntity> {

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByDocumentNumber(String documentNumber);

    List<UserEntity> id(Long id);
}
