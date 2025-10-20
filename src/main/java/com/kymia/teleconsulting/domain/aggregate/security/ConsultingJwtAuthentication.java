package com.kymia.teleconsulting.domain.aggregate.security;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;

import static java.util.Collections.singletonList;

public class ConsultingJwtAuthentication extends JwtAuthentication<ParsedToken> {

    public ConsultingJwtAuthentication(ParsedToken token) {
        super(token);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return singletonList(new SimpleGrantedAuthority("authenticated-customer"));
    }
}
