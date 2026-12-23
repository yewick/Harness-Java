package com.yewick.harness.api;

import com.yewick.harness.api.dto.SubmitTaskRequestDTO;
import com.yewick.harness.api.dto.SubmitTaskResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IHarnessTaskApi {
    Response<SubmitTaskResponseDTO> submitTask(SubmitTaskRequestDTO request);
}
