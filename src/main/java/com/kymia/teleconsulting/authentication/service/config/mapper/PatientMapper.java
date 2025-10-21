package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.InitPatient;
import com.kymia.teleconsulting.domain.aggregate.PatientDto;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;

public interface PatientMapper {

    Patient toEntity(PatientDto patientDto);
    PatientDto toDto(Patient patient);
    PatientResponse toResponse(Patient patient);
    Patient toEntity(InitPatient initPatient);
    InitPatient toInit(Patient patient);
}
