package org.zyh.codecheckzyh.service.codereview;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.dto.git.GitDiffReq;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;
import org.zyh.codecheckzyh.service.git.GitDiffService;
import org.zyh.codecheckzyh.service.llm.ILLMAi;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/23 20:22
 * @Version: 1.0
 */
@Service
public abstract class AbstractAiCodeReviewService implements IAiCodeReviewService {
    private static final Logger log = LoggerFactory.getLogger(AbstractAiCodeReviewService.class);

    @Autowired
    private GitDiffService gitDiffService;

    @Override
    public void exec(GitDiffReq gitDiffReq) {
        try {
            // 1. getDiffCode -- 获取diff代码
            String diff = getDiffCode(gitDiffReq);
            // 2. getLLM -- 获取LLM
            ILLMAi llm = getLLM();

            // 3. getLLMRequest  -- 封装LLM请求参数
            ChatCompletionRequestDTO llmRequest = getLLMRequest(diff);

            // 4. codeReview -- 代码审核
            ChatCompletionSyncResponseDTO codeReviewResult = codeReview(diff, llm);

            // 5. recordCodeReview -- 记录代码审核结果
            recordCodeReview(codeReviewResult.toString(),  gitDiffReq);

            // 6. sendCodeReviewResult -- 发送代码审核结果
            sendCodeReviewResult(codeReviewResult.getChoices().get(0).getMessage().getContent(), gitDiffReq);

            // 7. reportData -- 上报数据
        } catch (Exception e) {
            log.error("AbstractAiCodeReviewService exec error: {}", e.getMessage());
        }
    }


    protected abstract String getDiffCode(GitDiffReq gitDiffReq);

    protected abstract ILLMAi  getLLM();

    protected abstract ChatCompletionRequestDTO getLLMRequest(String diffCode);

    protected abstract ChatCompletionSyncResponseDTO codeReview(String diffCode, ILLMAi llm);

    protected abstract void recordCodeReview(String codeReviewResult, GitDiffReq gitDiffReq);

    protected abstract void sendCodeReviewResult(String codeReviewResult, GitDiffReq gitDiffReq);
}