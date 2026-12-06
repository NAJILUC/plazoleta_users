package com.pragma.users.jpa;

import com.pragma.users.jpa.entity.RoleEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.Optional;

public interface RoleJPARepository extends CrudRepository<RoleEntity, Long>, QueryByExampleExecutor<RoleEntity> {

    Optional<RoleEntity> findByName(String name);
}
