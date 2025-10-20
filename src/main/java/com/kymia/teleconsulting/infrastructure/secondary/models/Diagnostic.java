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

    @Column(nullable = false)
    private Boolean finalDiagnostic;

    @Column(nullable = false)
    private String prescription;

    @Column
    private String diagnostic;

    @Column(nullable = false)
    private String treatment;//field duplicate it exists into Cas class

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cas_id")
    private Cas cas;
}
