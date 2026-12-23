package com.yewick.harness.api;

import com.yewick.harness.api.dto.AvailableModelResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessRuntimeModelQueryApi {

    Response<List<AvailableModelResponseDTO>> queryAll();
}
