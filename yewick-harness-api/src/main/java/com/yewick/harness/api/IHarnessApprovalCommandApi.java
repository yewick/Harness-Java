package com.yewick.harness.api;

import com.yewick.harness.api.dto.ApprovalActionResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IHarnessApprovalCommandApi {

    Response<ApprovalActionResponseDTO> approve(String sessionId);
}
