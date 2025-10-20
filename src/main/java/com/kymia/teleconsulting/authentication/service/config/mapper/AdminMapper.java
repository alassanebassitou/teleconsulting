package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.infrastructure.primary.resource.response.AdminResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Admin;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AdminMapper {

    //@Mapping(source = "person.type", target = "userType")
    AdminDto toDto(Admin admin);

    //@InheritInverseConfiguration
    Admin toEntity(AdminDto adminDto);
    AdminResponse convertToResponse(AdminDto adminDto);

}
