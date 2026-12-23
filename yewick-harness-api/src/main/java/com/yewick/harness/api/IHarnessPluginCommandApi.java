package com.yewick.harness.api;

import com.yewick.harness.api.dto.ActivatePluginRequestDTO;
import com.yewick.harness.api.dto.ActivatePluginResponseDTO;
import com.yewick.harness.api.dto.InstallPluginRequestDTO;
import com.yewick.harness.api.dto.InstallPluginResponseDTO;
import com.yewick.harness.api.dto.PluginLifecycleResponseDTO;
import com.yewick.harness.api.dto.RunPluginRequestDTO;
import com.yewick.harness.api.dto.RunPluginResponseDTO;
import com.yewick.harness.api.response.Response;

public interface IHarnessPluginCommandApi {

    Response<InstallPluginResponseDTO> installPlugin(InstallPluginRequestDTO request);

    Response<ActivatePluginResponseDTO> activatePlugin(ActivatePluginRequestDTO request);

    Response<RunPluginResponseDTO> runPlugin(RunPluginRequestDTO request);

    Response<PluginLifecycleResponseDTO> disablePlugin(String pluginId);

    Response<PluginLifecycleResponseDTO> enablePlugin(String pluginId);

    Response<PluginLifecycleResponseDTO> uninstallPlugin(String pluginId);
}
