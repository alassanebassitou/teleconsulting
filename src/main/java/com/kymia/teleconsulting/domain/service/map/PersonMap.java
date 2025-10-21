package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.PersonMapper;
import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PersonMap implements PersonMapper {

    private final ModelMapper modelMapper;

    @Override
    public PersonDto toDto(Person person) {
        return modelMapper.map(person, PersonDto.class);
    }
}
