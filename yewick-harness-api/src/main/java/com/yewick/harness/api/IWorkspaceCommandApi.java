package com.yewick.harness.api;

import com.yewick.harness.api.dto.CreateWorkspaceRequestDTO;
import com.yewick.harness.api.dto.RenameWorkspaceRequestDTO;
import com.yewick.harness.api.dto.ReorderWorkspaceRequestDTO;
import com.yewick.harness.api.dto.WorkspaceEntryResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IWorkspaceCommandApi {

    Response<List<WorkspaceEntryResponseDTO>> createWorkspace(CreateWorkspaceRequestDTO request);

    Response<List<WorkspaceEntryResponseDTO>> deleteWorkspace(String name);

    Response<List<WorkspaceEntryResponseDTO>> renameWorkspace(String name, RenameWorkspaceRequestDTO request);

    Response<List<WorkspaceEntryResponseDTO>> reorderWorkspaces(ReorderWorkspaceRequestDTO request);
}
