package com.kymia.teleconsulting.infrastructure.secondary.models;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.domain.enums.ActivitySector;
import com.kymia.teleconsulting.domain.enums.BloodGroup;
import com.kymia.teleconsulting.domain.enums.GroupAge;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
@DiscriminatorValue(value = "PATIENT")
public class Patient extends Person{

    @Column
    @Enumerated(EnumType.STRING)
    private GroupAge groupAge;

    @Column
    private String birthPlace;

    @Column
    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @Column
    private LocalDate birthDate;

    @Column
    @Enumerated(EnumType.STRING)
    private ActivitySector activitySector;

    @Column
    private String antecedents;

    @Column
    private Boolean completeProfile;

    @Column
    private Long userId;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private Set<Transaction> transactions;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private Set<Consultation> consultations;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private Set<Discussion> discussions;
}
