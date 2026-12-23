package com.yewick.harness.api;

import com.yewick.harness.api.dto.GoalViewResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IGoalQueryApi {

    Response<GoalViewResponseDTO> getGoal(String sessionId);
}
