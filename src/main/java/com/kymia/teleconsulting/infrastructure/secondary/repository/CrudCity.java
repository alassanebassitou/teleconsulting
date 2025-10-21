package com.kymia.teleconsulting.infrastructure.secondary.repository;

import com.kymia.teleconsulting.infrastructure.secondary.models.City;
import org.springframework.data.repository.CrudRepository;

public interface CrudCity extends CrudRepository<City, Long> {
}
