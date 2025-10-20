package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.PersonDto;

import java.util.Optional;

public interface UserRepository {

    Optional<PersonDto> findByEmail(String email);

    boolean existsUserByEmail( String email);
}
