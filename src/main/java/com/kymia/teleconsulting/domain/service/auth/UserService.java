package com.kymia.teleconsulting.domain.service.auth;

import com.google.common.base.Strings;
import com.google.common.collect.ImmutableMap;
import com.kymia.teleconsulting.authentication.service.AccessCheckerService;
import com.kymia.teleconsulting.authentication.service.JwtService;
import com.kymia.teleconsulting.authentication.service.dto.AuthenticationResponse;
import com.kymia.teleconsulting.domain.aggregate.security.ParsedToken;
import com.kymia.teleconsulting.domain.enums.UserStatus;
import com.kymia.teleconsulting.domain.enums.UserType;
import com.kymia.teleconsulting.domain.exception.InvalidPasswordException;
import com.kymia.teleconsulting.domain.exception.NotActiveUserException;
import com.kymia.teleconsulting.domain.exception.NotFoundException;
import com.kymia.teleconsulting.domain.exception.PendingUserException;
import com.kymia.teleconsulting.infrastructure.secondary.models.Patient;
import com.kymia.teleconsulting.infrastructure.secondary.models.Person;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPatientRepository;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudPersonRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import static io.jsonwebtoken.Claims.SUBJECT;

@Service
@RequiredArgsConstructor
public class UserService {

    @Value("${schedule.expiration.rendezvous.time}")
    Integer rendezvousExpirationTime;
    @Value("${schedule.expiration.payment.time}")
    Integer paymentExpirationTime;
    @Value("${schedule.expiration.validation.time}")
    Integer validationExpirationTime;

    private final CrudPersonRepository personRepository;

    private final CrudPatientRepository patientRepository;

    private final PasswordEncoder encoder;

    private final AuthenticationManager authenticationManager;

    private final AccessCheckerService accessCheckerService;

    private final JwtService tokenManger;

    public AuthenticationResponse getByLoginAndPwd(String email, String password, HttpServletResponse response) throws PendingUserException, NotActiveUserException, InvalidPasswordException {
        Person personByLogin = personRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User with email: "+accessCheckerService.getAuthenticatedUser()+" didn't find"));
        if (personByLogin.getStatus().equals(UserStatus.DRAFT)){
            throw new PendingUserException(accessCheckerService.getAuthenticatedUser(), email);
        } else if (!personByLogin.getStatus().equals(UserStatus.ACTIVE)) {
            throw new NotActiveUserException(accessCheckerService.getAuthenticatedUser(), email);
        }

        if (encoder.matches(password, personByLogin.getPassword())){
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
            UserDetails userDetails = User.withUsername(email)
                    .password(password)
                    .authorities(new ArrayList<>())
                    .build();

            ImmutableMap.Builder<String, Object> claimsPropertiesBuilder = ImmutableMap.builder();
            claimsPropertiesBuilder.put(SUBJECT, userDetails.getUsername());
            claimsPropertiesBuilder.put(ParsedToken.ROLE, personByLogin.getType());
            claimsPropertiesBuilder.put(ParsedToken.USER_ID, personByLogin.getId());
            claimsPropertiesBuilder.put(ParsedToken.RENDEZVOUS_LIMIT_TIME, rendezvousExpirationTime);
            claimsPropertiesBuilder.put(ParsedToken.PAYMENT_LIMIT_TIME, paymentExpirationTime);
            claimsPropertiesBuilder.put(ParsedToken.CONFIRMATION_LIMIT_TIME, validationExpirationTime);

            if (!personByLogin.getType().equals(UserType.ADMIN)){
                Patient patient = patientRepository.findById(personByLogin.getId())
                        .orElseThrow(() -> new NotFoundException(accessCheckerService.getAuthenticatedUser(), Patient.class, personByLogin.getId()));

                claimsPropertiesBuilder.put(ParsedToken.FIRSTNAME, patient.getFirstname());
                claimsPropertiesBuilder.put(ParsedToken.LASTNAME, patient.getLastname());
                if (!Strings.isNullOrEmpty(patient.getPhone())){
                    claimsPropertiesBuilder.put(ParsedToken.PHONE, patient.getPhone());
                }
                if (!Strings.isNullOrEmpty(patient.getPicture())){
                    claimsPropertiesBuilder.put(ParsedToken.PHOTO, patient.getPicture());
                }
                claimsPropertiesBuilder.put(ParsedToken.COMPLETE_PROFILE, true);
            }

            String jwtToken = tokenManger.generateTokenFromClaims(claimsPropertiesBuilder.build());
            tokenManger.addTokenToResponse(response, jwtToken);

            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .build();
        }else {
            throw new InvalidPasswordException(accessCheckerService.getAuthenticatedUser());
        }
    }
}
