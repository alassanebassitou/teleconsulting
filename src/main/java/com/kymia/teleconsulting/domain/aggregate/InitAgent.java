package com.kymia.teleconsulting.domain.aggregate;

import com.kymia.teleconsulting.domain.enums.Gender;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class InitAgent {

    @NotEmpty
    @Size(min = 2, max = 25, message = "Le nom de l'utilisateur doit contenir entre 2 et 25 charactères.")
    @NotNull
    private String lastname;

    @NotEmpty
    @Size(min = 2, max = 50, message = "Le prénom de l'utilisateur doit contenir entre 2 et 50 charactères.")
    @NotNull
    private String firstname;

    @NotEmpty
    @Email
    @NotNull
    @Size(min = 2, max = 50, message = "Le mail de l'utilisateur doit contenir entre 2 et 20 charactères.")
    private String email;

    @NotEmpty
    @NotNull
    @Size(min = 8, message = "Le mot de passe de l'utilisateur doit contenir au moins 8 charactères.")
    private String password;

    @NotEmpty
    @NotNull
    private String phone;

    //private String codeCity;
    //private String codeDomain;

    private String office;
    private String adresse;
    private Gender gender;
    private LocalDate diplomaDate;
    private String bibliographie;

    private Double consultationPrice;
    private String numeroPaiement;
    private String banque;
    private String rib;

}
