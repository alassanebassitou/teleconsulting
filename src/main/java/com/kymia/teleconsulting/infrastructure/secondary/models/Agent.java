package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.domain.enums.AgentType;
import com.kymia.teleconsulting.domain.enums.StatusAgent;
import com.kymia.teleconsulting.domain.enums.StudyLevel;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class Agent extends Person{

    @Column
    private String office;

    @Column
    private String address;

    @Column
    private String bibliography;

    @Column(nullable = false)
    private LocalDate diplomaDate;

    @Column(columnDefinition = "FLOAT DEFAULT 3.0")
    private Double noteMoyenne;

    @Column(columnDefinition = "INTEGER DEFAULT 0")
    private Integer nbrComments;

    @Column
    private String paymentNumber;

    @Column
    private String bank;

    @Column
    private String rib;

    @Column
    private String fonction;

    @Column
    @Enumerated(EnumType.STRING)
    private StudyLevel studyLevel;

    @Column
    private String number;

    @Column(nullable = false)
    private String registrationNumber;

    @Column(nullable = false)
    private String exerciseCountry;

    @Column
    private String fcmid;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusAgent statusAgent;

    @Column
    @Enumerated(EnumType.STRING)
    private AgentType agentType;

    @Column(columnDefinition = "DECIMAL(4,3)", nullable = false)
    private BigDecimal consultationPrice;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "domain_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    //@JsonIgnore
    private Domain domain;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "authority_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Authorities authorities;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private City city;

    @OneToMany(mappedBy = "agent")
    @JsonIgnore
    private Set<Discussion> discussions;

    @OneToOne(mappedBy = "agent", cascade = CascadeType.ALL)
    @JsonIgnore
    private Agenda agenda;
}
