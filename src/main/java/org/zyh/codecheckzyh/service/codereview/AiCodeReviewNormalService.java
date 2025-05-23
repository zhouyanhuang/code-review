package org.zyh.codecheckzyh.service.codereview;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;
import org.zyh.codecheckzyh.service.llm.ILLMAi;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/23 20:30
 * @Version: 1.0
 */
@Slf4j
@Service
public class AiCodeReviewNormalService extends AbstractAiCodeReviewService {
    @Override
    protected String getDiffCode() {
        return "";
    }

    @Override
    protected ILLMAi getLLM() {
        return null;
    }

    @Override
    protected ChatCompletionRequestDTO getLLMRequest(String diffCode) {
        return null;
    }

    @Override
    protected ChatCompletionSyncResponseDTO codeReview(String diffCode, ILLMAi llm) {
        return null;
    }

    @Override
    protected void recordCodeReview(String codeReviewResult) {

    }

    @Override
    protected void sendCodeReviewResult(String codeReviewResult) {

    }
}