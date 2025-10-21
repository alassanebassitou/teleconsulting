package com.kymia.teleconsulting.domain.aggregate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class InitPatient {

    @NotEmpty
    @Size(min = 2, max = 25, message = "Le nom de l'utilisateur doit contenir entre 2 et 25 charactères.")
    private String lastname;

    @NotEmpty
    @Size(min = 2, max = 50, message = "Le prénom de l'utilisateur doit contenir entre 2 et 50 charactères.")
    private String firstname;

    @NotEmpty
    @Email
    @Size(min = 5, max = 50, message = "Le mail de l'utilisateur doit contenir entre 5 et 20 charactères.")
    private String email;

    @NotEmpty
    @Size(min = 8, message = "Le mot de passe de l'utilisateur doit contenir au moins 8 charactères.")
    private String password;

    @Size(min = 8, message = "Le numéro de téléphone doit être d'au moins 8 caractères")
    @Pattern(regexp="^(0|[1-9][0-9]*)$")
    private String phone;
}
