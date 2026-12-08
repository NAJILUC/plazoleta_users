package com.pragma.users.model.password.getaways;

public interface PasswordEncoderGateway {

    String encode(String password);

    boolean matches(String password, String encodedPassword);
}
