package com.kymia.teleconsulting.authentication.service;

import com.kymia.teleconsulting.domain.aggregate.PersonDto;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class JwtUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        PersonDto person = userRepository.findByEmail(email)
                .orElseThrow();
        return new User(
                person.getEmail(),
                person.getPassword(),
                new ArrayList<>()
        );
    }
}
