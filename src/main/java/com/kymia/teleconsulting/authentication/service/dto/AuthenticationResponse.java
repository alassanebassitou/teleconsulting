package com.kymia.teleconsulting.authentication.service.dto;

import io.jsonwebtoken.lang.Assert;
import lombok.*;

@Builder
public record AuthenticationResponse(String token) {

    public AuthenticationResponse{
        Assert.notNull(token, "Token can not null");
    }
}
