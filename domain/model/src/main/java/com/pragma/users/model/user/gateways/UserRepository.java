package com.pragma.users.model.user.gateways;

import com.pragma.users.model.user.User;

public interface UserRepository {

    User save(User user);

    User findByEmail(String email);

    User findByDocumentNumber(String documentNumber);

    User findById(Long id);

    void deleteById(long id);
}
