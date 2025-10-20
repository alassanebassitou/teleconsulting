package com.kymia.teleconsulting.domain.exception;

public class NotActiveUserException extends Throwable {
    public NotActiveUserException(String authenticatedUser, String email) {
    }
}
