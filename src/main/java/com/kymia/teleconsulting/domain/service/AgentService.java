package com.kymia.teleconsulting.domain.service;

import com.kymia.teleconsulting.authentication.service.AccessCheckerService;
import com.kymia.teleconsulting.authentication.service.config.mapper.AgentMapper;
import com.kymia.teleconsulting.authentication.service.config.mapper.CityMapper;
import com.kymia.teleconsulting.authentication.service.config.mapper.DomainMapper;
import com.kymia.teleconsulting.domain.aggregate.CityDto;
import com.kymia.teleconsulting.domain.aggregate.DomainDto;
import com.kymia.teleconsulting.domain.aggregate.InitAgent;
import com.kymia.teleconsulting.domain.aggregate.InitPatient;
import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.domain.aggregate.response.PatientResponse;
import com.kymia.teleconsulting.domain.enums.StatusAgent;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.repository.AgentRepository;
import com.kymia.teleconsulting.domain.repository.CityRepository;
import com.kymia.teleconsulting.domain.repository.DomainRepository;
import com.kymia.teleconsulting.domain.repository.UserRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.*;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudAuthoritiesRepository;
import com.kymia.teleconsulting.shared.helper.ToolHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class AgentService {

    private final AgentRepository agentRepository;
    private final DomainRepository domainRepository;
    private final CityRepository cityRepository;
    private final CityMapper cityMapper;
    private final CrudAuthoritiesRepository authoritiesRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final AgentMapper agentMapper;
    private final DomainMapper domainMapper;
    private final ToolHelper toolHelper;
    private final AccessCheckerService accessCheckerService;


    @Transactional
    public AgentResponse create(InitAgent initAgent) throws MultipleUsersFoundWithEmailException, InvalidEmailException {
        log.info("InitAgent credentials: {} and {}", initAgent.getEmail(), initAgent.getPassword());
        // Check if the mail enter is in the right format
        Pattern pattern = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}");
        Matcher mat = pattern.matcher(initAgent.getEmail());

        // If the mail is in the right format, we create the doctor and return it
        if (mat.matches()) {
            if (userRepository.existsUserByEmail(initAgent.getEmail())) {
                throw new MultipleUsersFoundWithEmailException(initAgent.getEmail());
            } else {

                //Create a domain if it doesn't exist
                DomainDto domainDto = domainRepository.findByName("dermato")
                        .orElseGet(() -> {
                            Domain domain = new Domain();
                            domain.setName("dermato");
                            domain.setFunctionName("name");
                            domain.setDescription("description");
                            domain.setIcon("Icon");
                            return domainRepository.save(domain);
                        });
                log.info("DomainDto param: {} and {}", domainDto.getName(), domainDto.getFunctionName());

                Authorities authorities = authoritiesRepository.findByName(UserType.AGENT.name())
                        .orElseGet(() -> {
                            Authorities auth = new Authorities();
                            auth.setName(UserType.AGENT.name());
                            Authorities authSaved = authoritiesRepository.save(auth);
                            return authSaved;
                        });

                Domain domain = domainMapper.toEntity(domainDto);
                log.info("Domain param: {} and {}", domain.getName(), domain.getFunctionName());

                Agent agent = agentMapper.toEntity(initAgent);

                log.info("Agent credentials: {} and {}", agent.getEmail(), agent.getPassword());

                City city = new City();
                city.setName("Cotonou");
                city.setLongitude(2.9);
                city.setLatitude(2.5);
                CityDto citySaved = cityRepository.save(city);

                /*if (doctorDto.getCityId() != null) {
                    City city = cityRepository.findById(doctorDto.getCityId())
                            .orElseThrow(() -> new NotFoundException(accessCheckerService.getAuthenticatedUser(), City.class, doctorDto.getCityId()));
                    doctor.setCity(city);
                } else if (doctorDto.getCityName() != null) {
                    City city = cityRepository.findByNameContainingIgnoreCase(doctorDto.getCityName()).get(0);
                    doctor.setCity(city);
                }*/

                String code = toolHelper.generateCode();
                agent.setPassword(encoder.encode(agent.getPassword()));
                agent.setType(UserType.AGENT);
                agent.setStatus(UserStatus.ACTIVE);
                agent.setRegistrationNumber("db-98776");
                agent.setExerciseCountry("Cotonou");
                agent.setStatusAgent(StatusAgent.DRAFT);
                agent.setAuthorities(authorities);
                agent.setCity(cityMapper.toEntity(citySaved));
                agent.setValidationPin(encoder.encode(code));
                agent.setDomain(domain);

                AgentResponse response = agentRepository.save(agent);
                log.info("Agent response credentials: {}", response.getEmail());
                return response;
            }
        } else {
            throw new InvalidEmailException(accessCheckerService.getAuthenticatedUser(), initAgent.getEmail());
        }
    }
}
