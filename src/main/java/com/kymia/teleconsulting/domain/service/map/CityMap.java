package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.CityMapper;
import com.kymia.teleconsulting.domain.aggregate.CityDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.City;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CityMap implements CityMapper {

    private final ModelMapper modelMapper;

    @Override
    public CityDto toDto(City city) {
        return modelMapper.map(city, CityDto.class);
    }

    @Override
    public City toEntity(CityDto citySaved) {
        return modelMapper.map(citySaved, City.class);
    }
}
