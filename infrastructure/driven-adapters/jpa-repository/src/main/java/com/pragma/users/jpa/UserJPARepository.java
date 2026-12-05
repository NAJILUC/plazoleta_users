package com.pragma.users.jpa;

import com.pragma.users.jpa.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

public interface UserJPARepository extends CrudRepository<UserEntity, Long>, QueryByExampleExecutor<UserEntity> {
}
