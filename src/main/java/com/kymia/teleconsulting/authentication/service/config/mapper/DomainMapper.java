package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.DomainDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Domain;

public interface DomainMapper {
    DomainDto toDto(Domain domain);
    Domain toEntity(DomainDto dto);
}
