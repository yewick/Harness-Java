package com.yewick.harness.api.stream;

import com.yewick.harness.api.dto.StartWorkflowRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IWorkflowStreamApi {

    SseEmitter stream(StartWorkflowRequestDTO request);
}
