package com.yewick.harness.api.dto;

public record SessionListRequestDTO(
        String workspaceId,
        int offset,
        int limit
) {
}
