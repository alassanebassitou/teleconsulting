package com.kymia.teleconsulting.domain.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MultipleUsersFoundWithEmailException extends Throwable {
    public MultipleUsersFoundWithEmailException(String email) {
    }
}
