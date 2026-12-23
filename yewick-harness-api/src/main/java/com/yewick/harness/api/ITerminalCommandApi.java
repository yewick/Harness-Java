package com.yewick.harness.api;

import com.yewick.harness.api.dto.TerminalOpenRequestDTO;
import com.yewick.harness.api.dto.TerminalSendRequestDTO;
import com.yewick.harness.api.dto.TerminalSendResponseDTO;
import com.yewick.harness.api.dto.TerminalSessionResponseDTO;
import com.yewick.harness.api.response.Response;

public interface ITerminalCommandApi {

    Response<TerminalSessionResponseDTO> open(TerminalOpenRequestDTO request);

    Response<TerminalSendResponseDTO> send(String sessionId, TerminalSendRequestDTO request);

    Response<TerminalSessionResponseDTO> close(String sessionId);
}
