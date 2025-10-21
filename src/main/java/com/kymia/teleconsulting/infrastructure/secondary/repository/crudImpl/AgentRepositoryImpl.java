package com.kymia.teleconsulting.infrastructure.secondary.repository.crudImpl;

import com.kymia.teleconsulting.authentication.service.config.mapper.AgentMapper;
import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.domain.repository.AgentRepository;
import com.kymia.teleconsulting.infrastructure.secondary.models.Agent;
import com.kymia.teleconsulting.infrastructure.secondary.repository.CrudAgentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AgentRepositoryImpl implements AgentRepository {

    private final CrudAgentRepository crudAgentRepository;
    private final AgentMapper agentMapper;

    @Override
    public AgentResponse save(Agent agent) {
        Agent savedAgent = crudAgentRepository.save(agent);
        return agentMapper.toResponse(savedAgent);
    }
}
