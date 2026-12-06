package com.pragma.users.jpa;

import com.pragma.users.jpa.entity.RoleEntity;
import com.pragma.users.jpa.helper.AdapterOperations;
import com.pragma.users.model.role.Role;
import com.pragma.users.model.role.gateways.RoleRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class RoleJPARepositoryAdapter extends AdapterOperations<Role, RoleEntity, Long, RoleJPARepository>
        implements RoleRepository {

    public RoleJPARepositoryAdapter(RoleJPARepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Role.class));
    }

    @Override
    public Role findByName(String name) {
        Optional<RoleEntity> roleEntityOptional = repository.findByName(name);
        return roleEntityOptional.map(roleEntity -> mapper.map(roleEntity, Role.class)).orElse(null);
    }
}
