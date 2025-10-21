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
public class DomainDto {

    private Long id;

    @NotEmpty
    @NotNull
    @Size(max = 50, message = "Le domaine d'activité doit faire au plus 50 charactères.")
    private String name;

    @Size(max = 50, message = "La fonction lié au domaine d'activité doit faire au plus 50 charactères.")
    private String functionName;

    @NotEmpty
    @NotNull
    private String description;
}
