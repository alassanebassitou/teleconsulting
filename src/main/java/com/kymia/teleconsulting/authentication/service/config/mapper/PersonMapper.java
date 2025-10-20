package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import org.mapstruct.Mapper;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonDto toDto(Person person);
}
