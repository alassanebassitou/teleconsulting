package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.CityDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.City;

public interface CityMapper {
    CityDto toDto(City city);
    City toEntity(CityDto citySaved);
}
