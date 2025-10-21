package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.DomainMapper;
import com.kymia.teleconsulting.domain.aggregate.DomainDto;
import com.kymia.teleconsulting.domain.repository.DomainRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Domain;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudDomainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DomainRepositoryImpl implements DomainRepository {

    private final CrudDomainRepository crudDomainRepository;
    private final DomainMapper domainMapper;

    @Override
    public DomainDto save(Domain domain) {
        Domain domainSaved = crudDomainRepository.save(domain);
        return domainMapper.toDto(domainSaved);
    }

    @Override
    public Optional<DomainDto> findByName(String name) {
        return crudDomainRepository.findByName(name)
                .map(domainMapper::toDto);
    }
}
