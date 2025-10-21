package com.kymia.teleconsulting.domain.aggregate;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CityDto {

    private Long id;

    @NotEmpty
    @NotNull
    @Size(min = 2, max = 50, message = "Le nom du pays doit contenir entre 2 et 50 charactères.")
    private String name;

    private Double longitude;
    private Double latitude;

    @NotNull
    private String countryId;

}
