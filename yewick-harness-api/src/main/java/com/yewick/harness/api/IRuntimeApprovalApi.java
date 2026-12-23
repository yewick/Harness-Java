package com.yewick.harness.api;

import com.yewick.harness.api.dto.ResolveRuntimeApprovalRequestDTO;
import com.yewick.harness.api.dto.ResolveRuntimeApprovalResponseDTO;
import com.yewick.harness.api.dto.RuntimeApprovalResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IRuntimeApprovalApi {

    Response<List<RuntimeApprovalResponseDTO>> listPending();

    Response<ResolveRuntimeApprovalResponseDTO> resolve(
            String approvalId,
            ResolveRuntimeApprovalRequestDTO request
    );
}
