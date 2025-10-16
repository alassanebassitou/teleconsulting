package com.kymia.teleconsulting.domain.enums;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum UserType {
    ADMIN(false,false,false,"Administrateur de la plateforme"),
    AGENT(false, false, true, "Agent"),
    PATIENT(false, false, false,"Patient");

    public static final int ROLE_LENTGH = 16;
    private final boolean admin;
    private final boolean authorizedForAllServices;
    private final boolean authorizedForAllServicesInParticularPCN;
    private final String label;

    public boolean hasFeature(Feature... features){
        return Stream.of(features)
                .map(Feature::getRoles)
                .allMatch(roles -> roles.contains(this));
    }

}
