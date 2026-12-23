package com.yewick.harness.api.gateway;

import com.yewick.harness.api.gateway.dto.GatewayStreamRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IGatewayStreamApi {

    SseEmitter stream(GatewayStreamRequestDTO request);
}
