package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.domain.enums.DiscussionEntityType;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Getter
@Setter
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Discussion extends Auditable<Person> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(name = "entity_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DiscussionEntityType discussionEntityType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "agent_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Agent agent;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name ="consultation_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Consultation consultation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cas_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Cas cas;

}
