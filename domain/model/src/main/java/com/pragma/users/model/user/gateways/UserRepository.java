package com.pragma.users.model.user.gateways;

import com.pragma.users.model.user.User;

public interface UserRepository {

    User save(User user);
}
