package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface PersonRepository<T extends Person> extends CrudRepository<Person, Long> {
}
