package com.pragma.users.jpa;

import com.pragma.users.jpa.entity.UserEntity;
import com.pragma.users.jpa.helper.AdapterOperations;
import com.pragma.users.model.user.User;
import com.pragma.users.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserJPARepositoryAdapter extends AdapterOperations<User, UserEntity, Long, UserJPARepository>
        implements UserRepository {

    public UserJPARepositoryAdapter(UserJPARepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public User findByEmail(String email) {
        return repository.findByEmail(email)
                .map(entity -> mapper.map(entity, User.class))
                .orElse(null);
    }

    @Override
    public User findByDocumentNumber(String documentNumber) {
        return repository.findByDocumentNumber(documentNumber)
                .map(entity -> mapper.map(entity, User.class))
                .orElse(null);
    }

    @Override
    public void deleteById(long id) {
        repository.deleteById(id);
    }
}
