package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Diagnostic extends Auditable<Agent> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Long id;

    @Column
    private Boolean finalDiagnostic;

    @Column
    private String prescription;

    @Column
    private String diagnostic;

    @Column
    private String treatment;

    @OneToOne(cascade = CascadeType.ALL)
    private Agent agent;

    @OneToOne(cascade = CascadeType.ALL)
    private Cas cas;
}
