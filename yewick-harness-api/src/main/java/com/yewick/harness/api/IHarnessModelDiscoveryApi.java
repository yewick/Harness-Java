package com.yewick.harness.api;

import com.yewick.harness.api.dto.DiscoverModelsRequestDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessModelDiscoveryApi {

    Response<List<String>> discover(DiscoverModelsRequestDTO request);
}
