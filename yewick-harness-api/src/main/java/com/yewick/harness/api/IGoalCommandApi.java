package com.yewick.harness.api;

import com.yewick.harness.api.dto.GoalCommandRequestDTO;
import com.yewick.harness.api.dto.GoalViewResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IGoalCommandApi {

    Response<GoalViewResponseDTO> apply(String sessionId, GoalCommandRequestDTO request);
}
