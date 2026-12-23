package com.yewick.harness.api;

import com.yewick.harness.api.dto.StartWorkflowRequestDTO;
import com.yewick.harness.api.dto.WorkflowEventResponseDTO;
import com.yewick.harness.api.dto.WorkflowStartResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.function.Consumer;

public interface IWorkflowCommandApi {

    Response<WorkflowStartResponseDTO> start(StartWorkflowRequestDTO request);

    Response<WorkflowStartResponseDTO> startStreaming(
            StartWorkflowRequestDTO request,
            Consumer<WorkflowEventResponseDTO> eventSink
    );

    Response<Void> cancel(String runId, String reason);
}
