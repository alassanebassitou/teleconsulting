package com.kymia.teleconsulting.domain.repository;

import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Agent;

public interface AgentRepository {
    AgentResponse save(Agent agent);
}
