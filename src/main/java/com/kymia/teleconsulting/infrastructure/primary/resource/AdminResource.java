package com.kymia.teleconsulting.infrastructure.primary.resource;

import com.kymia.teleconsulting.authentication.service.config.mapper.AdminMapper;
import com.kymia.teleconsulting.domain.aggregate.AdminDto;
import com.kymia.teleconsulting.infrastructure.primary.resource.response.AdminResponse;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
@Slf4j
public class AdminResource {

    private final AdminService adminService;
    private final AdminMapper adminMapper;

    @PostMapping
    public ResponseEntity<AdminResponse> create(@Valid @RequestBody AdminDto adminDto) throws MultipleUsersFoundWithEmailException, InvalidEmailException {
        log.info("Here is the adminDto email object: {}", adminDto.getEmail());
        AdminDto admin = adminService.create(adminDto);
        return ResponseEntity.status(HttpStatus.OK)
                .body(adminMapper.convertToResponse(admin));
    }
}
