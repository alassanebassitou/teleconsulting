package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.infrastructure.secondary.models.Domain;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudDomainRepository extends CrudRepository<Domain, Long> {
    Optional<Domain> findByName(String name);
}
