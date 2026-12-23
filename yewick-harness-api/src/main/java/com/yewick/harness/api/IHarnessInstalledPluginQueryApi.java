package com.yewick.harness.api;

import com.yewick.harness.api.dto.InstalledPluginResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessInstalledPluginQueryApi {

    Response<List<InstalledPluginResponseDTO>> listInstalledPlugins();
}
