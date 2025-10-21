package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.CityMapper;
import com.kymia.teleconsulting.domain.aggregate.CityDto;
import com.kymia.teleconsulting.domain.repository.CityRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.City;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudCity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CityRepositoryImpl implements CityRepository {

    private final CrudCity crudCity;
    private final CityMapper cityMapper;

    @Override
    public Optional<CityDto> findByCode(String code) {
        return Optional.empty();
    }

    @Override
    public CityDto save(City city) {
        City citySaved = crudCity.save(city);
        return cityMapper.toDto(citySaved);
    }
}
