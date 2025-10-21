package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.PatientMapper;
import com.kymia.teleconsulting.domain.aggregate.PatientDto;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.domain.repository.PatientRepository;
import com.kymia.teleconsulting.domain.service.map.PatientMap;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPatientRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PatientRepositoryImpl implements PatientRepository {

    private final CrudPatientRepository crudPatientRepository;
    private final PatientMap patientMap;

    @Override
    public PatientResponse savePatient(Patient patient) {
        Patient patientSaved = crudPatientRepository.save(patient);
        return patientMap.toResponse(patientSaved);
    }
}
