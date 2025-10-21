package com.kymia.teleconsulting.domain.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class InvalidEmailException extends Throwable {
    public InvalidEmailException(String authenticatedUser, @NotEmpty @Email @NotNull @Size String email) {
    }
}
