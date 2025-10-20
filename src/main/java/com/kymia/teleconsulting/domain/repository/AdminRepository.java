package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.infrastructure.secondary.models.Admin;

public interface AdminRepository {
    AdminDto saveAdmin(Admin admin);
}
