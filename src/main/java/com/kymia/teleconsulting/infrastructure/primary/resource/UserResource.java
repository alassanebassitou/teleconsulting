package com.kymia.teleconsulting.infrastructure.primary.resource;

import com.kymia.teleconsulting.authentication.service.dto.AuthenticationRequest;
import com.kymia.teleconsulting.authentication.service.dto.AuthenticationResponse;
import com.kymia.teleconsulting.domain.exception.InvalidPasswordException;
import com.kymia.teleconsulting.domain.exception.NotActiveUserException;
import com.kymia.teleconsulting.domain.exception.PendingUserException;
import com.kymia.teleconsulting.domain.service.auth.UserService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor

public class UserResource {

    private final UserService userService;


    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request, HttpServletResponse response) throws PendingUserException, NotActiveUserException, InvalidPasswordException {
        AuthenticationResponse authUser = userService.getByLoginAndPwd(request.getEmail(), request.getPassword(), response);
        return ResponseEntity.ok(authUser);
    }
}
