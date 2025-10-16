package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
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
public class WorkPattern extends Auditable<Person> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private DayOfWeek available;

    @Column
    private LocalTime availableStartTime;

    @Column
    private LocalTime availableEndTime;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "workPatterns")
    @JsonIgnore
    private Set<Agent> agents;
}
