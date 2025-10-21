package com.kymia.teleconsulting.domain.aggregate.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DomainResponse {
    private String id;
    private String name;
    private Double consultationPrice;
    private String fonctionName;
    private String icon;
}
