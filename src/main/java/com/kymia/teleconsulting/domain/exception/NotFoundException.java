package com.kymia.teleconsulting.domain.exception;


public class NotFoundException extends RuntimeException{
    public NotFoundException(String authenticatedUser, Class<?> patientClass, Long id) {
    }
}
