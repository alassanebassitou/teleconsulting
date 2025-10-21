package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.CityDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.City;

import java.util.Optional;

public interface CityRepository {

    Optional<CityDto> findByCode(String code);
    CityDto save(City city);
}
