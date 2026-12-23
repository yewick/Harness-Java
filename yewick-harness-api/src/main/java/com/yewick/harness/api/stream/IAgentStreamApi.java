package com.yewick.harness.api.stream;

import com.yewick.harness.api.dto.AgentMessageRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IAgentStreamApi {

    SseEmitter sendMessageStreaming(AgentMessageRequestDTO request);
}
