package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.AdminMapper;
import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.domain.repository.AdminRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Admin;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudAdminRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Slf4j
public class AdminRepositoryImpl implements AdminRepository {

    private final CrudAdminRepository crudAdminRepository;
    private final AdminMapper adminMapper;

    @Override
    public AdminDto saveAdmin(Admin admin) {
        Admin admin1 = crudAdminRepository.save(admin);
        return Admin.toDto(admin1);
    }
}
