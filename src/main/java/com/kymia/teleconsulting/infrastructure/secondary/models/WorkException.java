package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Entity
@Getter
@Setter
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class WorkException extends Auditable<Person> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private LocalDate availableDate;

    @Column
    private LocalTime newStartTime;

    @Column
    private LocalTime newEndTime;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "workExceptions")
    @JsonIgnore
    private Set<Agent> agents;
}
