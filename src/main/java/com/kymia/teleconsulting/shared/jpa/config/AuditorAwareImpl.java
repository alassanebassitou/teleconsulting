package com.kymia.teleconsulting.shared.jpa.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component(value = "auditorProvider")
public class AuditorAwareImpl implements AuditorAware<Object> {


    @Override
    public Optional<Object> getCurrentAuditor() {
        return Optional.empty();
    }
}
