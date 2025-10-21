package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.DomainDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Domain;

import java.util.Optional;

public interface DomainRepository {
    DomainDto save(Domain domain);
    Optional<DomainDto> findByName(String name);
}
