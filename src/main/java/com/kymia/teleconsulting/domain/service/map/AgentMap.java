package com.kymia.teleconsulting.domain.service.map;

import com.kymia.teleconsulting.authentication.service.config.mapper.AgentMapper;
import com.kymia.teleconsulting.domain.aggregate.AgentDto;
import com.kymia.teleconsulting.domain.aggregate.InitAgent;
import com.kymia.teleconsulting.domain.aggregate.response.AgentResponse;
import com.kymia.teleconsulting.infrastructure.secondary.models.Agent;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AgentMap implements AgentMapper {

    private final ModelMapper modelMapper;

    @Override
    public AgentResponse toResponse(Agent agent) {
        return modelMapper.map(agent, AgentResponse.class);
    }

    @Override
    public Agent toEntity(InitAgent initAgent) {
        return modelMapper.map(initAgent, Agent.class);
    }
}
