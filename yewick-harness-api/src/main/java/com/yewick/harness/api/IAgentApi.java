package com.yewick.harness.api;

import com.yewick.harness.api.dto.AgentMessageRequestDTO;
import com.yewick.harness.api.dto.AgentMessageResponseDTO;
import com.yewick.harness.api.dto.AgentToolCallEventResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IAgentApi {
    Response<AgentMessageResponseDTO> sendMessage(AgentMessageRequestDTO request);

    Response<AgentMessageResponseDTO> sendMessageStreaming(
            AgentMessageRequestDTO request,
            java.util.function.Consumer<String> deltaSink,
            java.util.function.Consumer<String> reasoningSink,
            java.util.function.Consumer<AgentToolCallEventResponseDTO> toolCallSink,
            Runnable finishSink);

    Response<String> getAgentStatus(String agentId);

    Response<Void> cancelAgent(String agentId);
}
