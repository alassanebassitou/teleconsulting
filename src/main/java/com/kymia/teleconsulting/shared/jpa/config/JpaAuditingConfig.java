package com.kymia.teleconsulting.shared.jpa.config;

import com.kymia.teleconsulting.authentication.service.config.mapper.PersonMapper;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@RequiredArgsConstructor
public class JpaAuditingConfig {

    private final UserRepository userRepository;
    private final PersonMapper personMapper;

    @Bean
    AuditorAware<Object> auditorProvider(){
        return new AuditorAwareImpl(userRepository, personMapper);
    }
}
