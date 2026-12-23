package com.yewick.harness.api;

import com.yewick.harness.api.dto.WorkspaceEntryResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IWorkspaceQueryApi {

    Response<List<WorkspaceEntryResponseDTO>> getWorkspaces();

    Response<List<String>> listDirectories(String path);
}
