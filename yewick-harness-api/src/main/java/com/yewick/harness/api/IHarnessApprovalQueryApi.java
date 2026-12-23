package com.yewick.harness.api;

import com.yewick.harness.api.dto.PendingApprovalResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessApprovalQueryApi {

    Response<List<PendingApprovalResponseDTO>> listPendingApprovals(int limit);
}
