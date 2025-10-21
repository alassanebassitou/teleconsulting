package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.PatientDto;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;

public interface PatientRepository {
    PatientResponse savePatient(Patient patient);
}
