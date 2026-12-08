package com.pragma.users.model.security.getaway;

import com.pragma.users.model.security.TokenPayload;

public interface TokenProviderGetaway {

    String generateToken(TokenPayload payload);
}
