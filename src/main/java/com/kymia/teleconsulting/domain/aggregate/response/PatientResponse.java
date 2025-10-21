package com.kymia.teleconsulting.domain.aggregate.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kymia.teleconsulting.domain.enums.ActivitySector;
import com.kymia.teleconsulting.domain.enums.BloodGroup;
import com.kymia.teleconsulting.domain.enums.Gender;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientResponse {

    private Long id;
    private String email;
    private String lastname;
    private String firstname;
    private CityResponse city;
    private String phone;
    private String photo;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    private LocalDate birthdate;
    private BloodGroup bloodGroup;
    private Gender gender;
    private ActivitySector activitySector;
    private String antecedents;
    private Boolean completeProfile;
    private List<TransactionResponse> transactions;
    private List<ConsultationResponse> consultations;
}
