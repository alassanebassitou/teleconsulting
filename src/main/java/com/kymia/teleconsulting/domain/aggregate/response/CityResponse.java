package com.kymia.teleconsulting.domain.aggregate.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CityResponse {

    private String id;
    private String name;
    private Double longitude;
    private Double latitude;
}
