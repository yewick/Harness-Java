package com.yewick.harness.api.gateway.dto;

import com.yewick.harness.api.dto.AgentMessageRequestDTO;
import com.yewick.harness.api.dto.StartWorkflowRequestDTO;

public record GatewayStreamRequestDTO(
        String source,
        AgentMessageRequestDTO agent,
        StartWorkflowRequestDTO workflow
) {
    public GatewayStreamRequestDTO {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("source must be non-blank");
        }
    }
}
