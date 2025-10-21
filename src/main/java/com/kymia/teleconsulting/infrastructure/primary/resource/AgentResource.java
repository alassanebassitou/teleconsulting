package com.kymia.teleconsulting.infrastructure.primary.resource;

import com.kymia.teleconsulting.domain.aggregate.InitAgent;
import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.domain.exception.InvalidEmailException;
import com.kymia.teleconsulting.domain.exception.MultipleUsersFoundWithEmailException;
import com.kymia.teleconsulting.domain.service.AgentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agents")
@RequiredArgsConstructor
public class AgentResource {

    private final AgentService agentService;

    @PostMapping("/register")
    public ResponseEntity<AgentResponse> create(@Valid @RequestBody InitAgent initAgent) throws MultipleUsersFoundWithEmailException, InvalidEmailException {
        AgentResponse response = agentService.create(initAgent);
        return ResponseEntity.ok(response);
    }
}
