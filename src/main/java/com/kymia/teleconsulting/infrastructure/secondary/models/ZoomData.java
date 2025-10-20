package com.kymia.teleconsulting.infrastructure.secondary.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kymia.teleconsulting.shared.jpa.Auditable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ZoomData extends Auditable<Person> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Integer duration;

    @Column(nullable = false)
    private String hostId;
    private String joinUrl;
    private LocalTime startTime;
    private String startUrl;

    @Column(nullable = false)
    private String status;
    private String timeZone;
    private String topic;

    @Column(nullable = false)
    private Integer type;

    @Column(nullable = false)
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "consultation_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Consultation consultation;
}
