package com.yewick.harness.api;

import com.yewick.harness.api.dto.InstalledPluginResponseDTO;
import com.yewick.harness.api.dto.PluginInventoryResponseDTO;
import com.yewick.harness.api.dto.QueryPluginStatusResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessPluginQueryApi {

    Response<List<InstalledPluginResponseDTO>> listInstalledPlugins();

    Response<PluginInventoryResponseDTO> listPluginInventory();

    Response<QueryPluginStatusResponseDTO> queryPluginStatus(String pluginId);
}
