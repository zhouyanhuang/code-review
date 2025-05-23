package org.zyh.codecheckzyh.service.llm;

import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;

public interface ILLMAi {
    ChatCompletionSyncResponseDTO chatCompletionSync(ChatCompletionRequestDTO requestDTO);
}
