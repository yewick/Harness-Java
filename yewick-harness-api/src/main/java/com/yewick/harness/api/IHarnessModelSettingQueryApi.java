package com.yewick.harness.api;

import com.yewick.harness.api.dto.ModelSettingResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessModelSettingQueryApi {

    Response<List<ModelSettingResponseDTO>> queryAll();
}
