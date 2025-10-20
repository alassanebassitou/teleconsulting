package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.PersonMapper;
import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final CrudPersonRepository crudPersonRepository;
    private final PersonMapper personMapper;
    //private final

    @Override
    public Optional<PersonDto> findByEmail(String email) {
        return crudPersonRepository.findByEmail(email)
                .map(personMapper::toDto);
    }

    @Override
    public boolean existsUserByEmail(String email) {
        return crudPersonRepository.existsByEmail(email);
    }
}
