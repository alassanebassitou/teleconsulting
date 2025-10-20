package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Entity
@Table
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Authorities implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "authority", nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "authorities", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Agent> agents;

    @OneToMany(mappedBy = "authorities", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Permission> permissions;

}
