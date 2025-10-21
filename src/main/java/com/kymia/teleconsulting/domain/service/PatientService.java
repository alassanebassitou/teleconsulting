package com.kymia.teleconsulting.domain.service;

import com.kymia.teleconsulting.authentication.service.AccessCheckerService;
import com.kymia.teleconsulting.authentication.service.config.mapper.PatientMapper;
import com.kymia.teleconsulting.domain.aggregate.InitPatient;
import com.kymia.teleconsulting.domain.aggregate.PatientDto;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.repository.PatientRepository;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.domain.service.map.PatientMap;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;
import com.kymia.teleconsulting.shared.helper.ToolHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PatientMap map;
    private final ToolHelper toolHelper;
    private final PasswordEncoder encoder;
    private final AccessCheckerService accessCheckerService;

    @Transactional
    public PatientResponse create(InitPatient initPatient) throws MultipleUsersFoundWithEmailException, InvalidEmailException {

        log.info("InitPatient credentials: {} and {}", initPatient.getEmail(), initPatient.getPassword());
        // Check if the mail enter is in the right format
        Pattern pattern = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}");
        Matcher mat = pattern.matcher(initPatient.getEmail());

        // If the mail is in the right format, we create the patient and return it
        if (mat.matches()) {
            if (userRepository.existsUserByEmail(initPatient.getEmail())) {
                throw new MultipleUsersFoundWithEmailException(initPatient.getEmail());
            } else {
                Patient patient = map.toEntity(initPatient);
                if (patient != null){
                    String code = toolHelper.generateCode();
                    patient.setPassword(encoder.encode(initPatient.getPassword()));
                    patient.setType(UserType.PATIENT);
                    patient.setStatus(UserStatus.DRAFT);
                    patient.setValidationPin(encoder.encode(code));
                    patient.setCompleteProfile(true);
                    patient.setAntecedents("Aucun");

                    log.info("Patient mapped infos: {} {}", patient.getEmail(), patient.getPassword());
                    PatientResponse response = patientRepository.savePatient(patient);
                    log.info("Patient response mapped infos: {}", response.getEmail());

                    return response;
                }else {
                    throw new RuntimeException("Mapping failed!");
                }
            }
        } else {
            throw new InvalidEmailException(accessCheckerService.getAuthenticatedUser(), initPatient.getEmail());
        }
    }

}
