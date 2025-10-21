package com.kymia.teleconsulting.authentication.service.config.mapper;

import com.kymia.teleconsulting.domain.aggregate.InitAgent;
import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Agent;

public interface AgentMapper {
    AgentResponse toResponse(Agent agent);
    Agent toEntity(InitAgent initAgent);
}
