package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface BasePersonRepository<T extends Person> extends CrudRepository<T, Long> {

}
