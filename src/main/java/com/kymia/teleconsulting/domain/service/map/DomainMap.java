package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.DomainMapper;
import com.kymia.teleconsulting.domain.aggregate.DomainDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Domain;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DomainMap implements DomainMapper {

    private final ModelMapper modelMapper;

    @Override
    public DomainDto toDto(Domain domain) {
        return modelMapper.map(domain, DomainDto.class);
    }

    @Override
    public Domain toEntity(DomainDto dto) {
        return modelMapper.map(dto, Domain.class);
    }
}
