package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.PatientMapper;
import com.kymia.teleconsulting.domain.repository.PatientRepository;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PatientRepositoryImpl implements PatientRepository {

    private final CrudPatientRepository crudPatientRepository;
    private final PatientMapper patientMapper;
}
