package com.yewick.harness.api;

import com.yewick.harness.api.dto.TerminalReadResponseDTO;
import com.yewick.harness.api.dto.TerminalSessionResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface ITerminalQueryApi {

    Response<List<TerminalSessionResponseDTO>> listSessions();

    Response<TerminalReadResponseDTO> read(String sessionId, int maxChars);
}
