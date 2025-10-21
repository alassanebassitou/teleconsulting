package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.PatientMapper;
import com.kymia.teleconsulting.domain.aggregate.InitPatient;
import com.kymia.teleconsulting.domain.aggregate.PatientDto;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PatientMap implements PatientMapper {

    private final ModelMapper modelMapper;

    @Override
    public Patient toEntity(PatientDto patientDto) {
        return modelMapper.map(patientDto, Patient.class);
    }

    @Override
    public PatientDto toDto(Patient patient) {
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientResponse toResponse(Patient patient) {
        return modelMapper.map(patient, PatientResponse.class);
    }

    @Override
    public Patient toEntity(InitPatient initPatient) {
        return modelMapper.map(initPatient, Patient.class);
    }

    @Override
    public InitPatient toInit(Patient patient) {
        return modelMapper.map(patient, InitPatient.class);
    }
}
