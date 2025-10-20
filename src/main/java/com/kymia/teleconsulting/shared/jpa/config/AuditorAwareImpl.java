package com.kymia.teleconsulting.shared.jpa.config;

import com.kymia.teleconsulting.authentication.service.config.mapper.AdminMapper;
import com.kymia.teleconsulting.authentication.service.config.mapper.PersonMapper;
import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.Optional;

@RequiredArgsConstructor
public class AuditorAwareImpl implements AuditorAware<Object> {

    private final UserRepository userRepository;
    private final PersonMapper personMapper;


    @Override
    public Optional<Object> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")){
            return Optional.ofNullable(null);
        }
        String username = authentication.getName();
        return Optional.ofNullable(username);
    }
}
