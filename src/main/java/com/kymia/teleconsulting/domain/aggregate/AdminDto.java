package com.kymia.teleconsulting.domain.aggregate;

import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdminDto {

    private Long id;

    @NotEmpty
    @NotNull
    @Email
    @Size(min = 2, max = 50, message = "Le mail de l'utilisateur doit contenir entre 2 et 20 charactères.")
    private String email;

    @NotEmpty
    @NotNull
    @Size(min = 8, message = "Le mot de passe de l'utilisateur doit contenir au moins 8 charactères.")
    private String password;

    @NotEmpty
    @NotNull(message = "Le nom de l'applicant ne peut pas etre null")
    @Size(min = 3)
    private String lastname;

    @NotEmpty
    @NotNull(message = "Le prénom de l'applicant ne peut pas etre null")
    @Size(min = 3)
    private String firstname;
    private UserStatus status;
    private String phone;
    private String picture;
    private UserType type;
}
