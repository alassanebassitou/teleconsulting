package com.kymia.teleconsulting.domain.aggregate.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kymia.teleconsulting.domain.enums.Gender;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AgentResponse {

    private String id;
    private String email;
    private UserStatus status;
    private String name;
    private String firstname;
    private CityResponse city;
    private String phone;
    private String photo;
    private String office;
    private String adresse;
    private Gender gender;
    private LocalDate diplomaDate;
    private String bibliographie;
    private int nbrConsult;
    private int experienceYears;
    private double noteMoyenne;
    private Integer nbrComments;
    private DomainResponse domain;
    private BigDecimal consultationPrice;
    private String numeroPaiement;
    private String banque;
    private String rib;
}
