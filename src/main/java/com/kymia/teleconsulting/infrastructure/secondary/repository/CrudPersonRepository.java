package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CrudPersonRepository extends BasePersonRepository<Person> {

    Optional<Person> findByEmail(String email);

    //@Query("SELECT p.email FROM Person p WHERE p.email= :email")
    boolean existsByEmail(String email);
}
