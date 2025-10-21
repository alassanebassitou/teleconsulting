package com.kymia.teleconsulting.infrastructure.primary.resource;

import com.kymia.teleconsulting.domain.aggregate.InitPatient;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.service.PatientService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Tag(name = "")
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientResource {

    private final PatientService patientService;

    @PostMapping("/register")
    public ResponseEntity<PatientResponse> create(@Valid @RequestBody InitPatient initPatient) throws MultipleUsersFoundWithEmailException, InvalidEmailException {
        log.info("Controller side InitPatient: {} {}", initPatient.getPassword(), initPatient.getEmail());
        PatientResponse response = patientService.create(initPatient);
        return ResponseEntity.ok(response);
    }
}
