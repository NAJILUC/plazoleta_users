package com.pragma.users.model.security.getaway;

import com.pragma.users.model.security.TokenPayload;

public interface ITokenProviderGetaway {

    String generateToken(TokenPayload payload);
}
