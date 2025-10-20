package com.kymia.teleconsulting.domain.service;

import com.kymia.teleconsulting.authentication.service.AccessCheckerService;
import com.kymia.teleconsulting.authentication.service.config.mapper.AdminMapper;
import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.repository.AdminRepository;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Admin;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;
    private final PasswordEncoder encoder;
    private final AccessCheckerService accessCheckerService;

    public AdminDto create(AdminDto adminDto) throws MultipleUsersFoundWithEmailException, InvalidEmailException {

        Pattern pattern = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}");
        Matcher mat = pattern.matcher(adminDto.getEmail());

        log.info("Here is the adminDto email object: {}", adminDto.getEmail());

        if (mat.matches()){
            if (userRepository.existsUserByEmail(adminDto.getEmail())){
                throw new MultipleUsersFoundWithEmailException(adminDto.getEmail());
            }else{
                Admin admin = Admin.toEntity(adminDto);
                admin.setPassword(encoder.encode(adminDto.getPassword()));
                admin.setStatus(UserStatus.ACTIVE);
                admin.setType(UserType.ADMIN);
                log.info("Here is the admin object: {}", admin.getStatus());

                AdminDto dto = adminRepository.saveAdmin(admin);
                log.info("Here is the adminDto password and email object: {} {}", dto.getPassword(), dto.getStatus());
                return dto;
            }
        }else {
            throw new InvalidEmailException(accessCheckerService.getAuthenticatedUser());
        }
    }
    /*private AdminDto from(Admin admin){
        AdminDto adminDto = new AdminDto();
        adminDto.setEmail(admin.getEmail());
        adminDto.setPassword(admin.getPassword());
        adminDto.setLastname(admin.getLastname());
        adminDto.setFirstname(admin.getFirstname());

        if (!Strings.isNullOrEmpty(admin.getPhone())){
            adminDto.setPhone(admin.getPhone());
        }
        if (!Strings.isNullOrEmpty(admin.getPicture())){
            adminDto.setPicture(admin.getPicture());
        }

        return adminDto;
    }*/
}


