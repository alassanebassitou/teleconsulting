package com.kymia.teleconsulting.domain.aggregate;

import com.kymia.teleconsulting.domain.enums.UserType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonDto {

    @NotNull(message = "")
    @Pattern(regexp = "")
    private String email;

    @NotNull(message = "")
    private String password;

    @NotNull(message = "")
    private String lastname;

    @NotNull(message = "")
    private String firstname;

    private String phone;

    private String photo;

    @NotNull(message = "")
    private UserType userType;
}
