package com.kymia.teleconsulting.domain.aggregate.response;

import com.kymia.teleconsulting.domain.enums.ConsultationStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConsultationResponse {

    private Long id;
    private String problemDescription;
    private String callUrl;
    private ConsultationStatus status;
    private Double note;
    private String comment;
    private String descriptionClinique;
    private String explorationParaclinique;
    private String traitement;
    private String evolution;
    private String diagnostique;
}
