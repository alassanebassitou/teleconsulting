package com.kymia.teleconsulting.authentication.service;

import com.kymia.teleconsulting.domain.aggregate.security.ParsedToken;
import com.kymia.teleconsulting.domain.enums.Feature;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccessCheckerService {

    public String getAuthenticatedUser(){
        Optional<Authentication> authenticationOptional = Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication());
        if (authenticationOptional.isPresent() && !(authenticationOptional.get() instanceof AnonymousAuthenticationToken)){
            ParsedToken token = this.getTokenFromAuthentication(authenticationOptional.get());
            return token.getFirstname() +" "+ token.getLastname();
        }else {
            return "";
        }
    }

    public boolean hasFeatures(Feature... features){
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
                .map(this::getTokenFromAuthentication)
                .map(ParsedToken::getRole)
                .map(role ->  role.hasFeature(features))
                .orElse(false);
    }

    public boolean hasFeature(Feature... feature){
        return hasFeature(feature);
    }

    private ParsedToken getTokenFromAuthentication(Authentication authentication) {
        return ((ParsedToken) authentication.getPrincipal());
    }

}
