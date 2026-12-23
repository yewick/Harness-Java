package com.yewick.harness.api;

import com.yewick.harness.api.dto.ConversationMessageResponseDTO;
import com.yewick.harness.api.dto.ConversationSessionSummaryResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

public interface IHarnessConsoleQueryApi {

    Response<List<ConversationSessionSummaryResponseDTO>> listRecentSessions(int limit, int offset);

    Response<List<ConversationMessageResponseDTO>> listMessages(String sessionId);
}
