package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.google.common.base.Strings;
import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.springframework.util.StringUtils;

@Entity
@Table
@Getter
@Setter
@Builder
@NoArgsConstructor
public class Admin extends Person{

    public static Admin toEntity(AdminDto adminDto){
        Admin admin = new Admin();
        admin.setEmail(adminDto.getEmail());
        admin.setPassword(adminDto.getPassword());
        admin.setLastname(adminDto.getLastname());
        admin.setFirstname(adminDto.getFirstname());

        if (!Strings.isNullOrEmpty(adminDto.getPhone())){
            admin.setPhone(adminDto.getPhone());
        }

        if (!Strings.isNullOrEmpty(adminDto.getPicture())){
            admin.setPhone(adminDto.getPicture());
        }
        return admin;
    }

    public static AdminDto toDto(Admin admin){
        AdminDto adminDto = new AdminDto();
        adminDto.setEmail(admin.getEmail());
        adminDto.setPassword(admin.getPassword());
        adminDto.setLastname(admin.getLastname());
        adminDto.setFirstname(admin.getFirstname());
        adminDto.setStatus(admin.getStatus());
        adminDto.setType(admin.getType());

        if (!Strings.isNullOrEmpty(admin.getPhone())){
            adminDto.setPhone(admin.getPhone());
        }

        if (!Strings.isNullOrEmpty(admin.getPicture())){
            adminDto.setPhone(admin.getPicture());
        }
        return adminDto;
    }
}
