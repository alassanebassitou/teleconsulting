package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.AdminMapper;
import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.infrastructure.primary.resource.response.AdminResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Admin;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminMap implements AdminMapper {

    private final ModelMapper modelMapper;

    @Override
    public AdminDto toDto(Admin admin) {
        return modelMapper.map(admin, AdminDto.class);
    }

    @Override
    public Admin toEntity(AdminDto adminDto) {
        return modelMapper.map(adminDto, Admin.class);
    }

    @Override
    public AdminResponse convertToResponse(AdminDto adminDto) {
        return modelMapper.map(adminDto, AdminResponse.class);
    }
}
