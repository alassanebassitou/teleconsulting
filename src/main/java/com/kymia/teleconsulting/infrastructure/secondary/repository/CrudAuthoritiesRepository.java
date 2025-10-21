package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.domain.enums.UserType;
import com.kymia.teleconsulting.infrastructure.secondary.models.Authorities;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudAuthoritiesRepository extends CrudRepository<Authorities, Long> {
    Optional<Authorities> findByName(String userType);
}
