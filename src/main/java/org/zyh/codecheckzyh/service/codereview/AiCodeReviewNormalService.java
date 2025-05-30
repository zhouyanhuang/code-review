package org.zyh.codecheckzyh.service.codereview;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.constant.enums.DeepSeekModelEnum;
import org.zyh.codecheckzyh.dto.git.GitDiffReq;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;
import org.zyh.codecheckzyh.dto.tal.TalWebhookReq;
import org.zyh.codecheckzyh.service.git.GitDiffService;
import org.zyh.codecheckzyh.service.llm.DeepSeekServiceImpl;
import org.zyh.codecheckzyh.service.llm.ILLMAi;
import org.zyh.codecheckzyh.service.llm.OpenAiServiceImpl;
import org.zyh.codecheckzyh.util.GsonUtil;
import org.zyh.codecheckzyh.util.OkHttpUtil;

import java.util.ArrayList;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/23 20:30
 * @Version: 1.0
 */
@Service
public class AiCodeReviewNormalService extends AbstractAiCodeReviewService {
    private static final Logger log = LoggerFactory.getLogger(AiCodeReviewNormalService.class);

    @Autowired
    private GitDiffService gitDiffService;
    @Autowired
    private OpenAiServiceImpl openAiService;
    @Autowired
    private DeepSeekServiceImpl deepSeekService;

    @Value("${webhook.tal.url}")
    private String webhookUrl;

    @Override
    protected String getDiffCode(GitDiffReq gitDiffReq) {
        log.info("AiCodeReviewNormalService getDiffCode");
        return gitDiffService.diff(gitDiffReq);
    }

    @Override
    protected ILLMAi getLLM() {
        return deepSeekService;
    }

    @Override
    protected ChatCompletionRequestDTO getLLMRequest(String diffCode) {
        ChatCompletionRequestDTO chatCompletionRequest = new ChatCompletionRequestDTO();
        chatCompletionRequest.setModel(DeepSeekModelEnum.V3.getModel());
        chatCompletionRequest.setMessages(new ArrayList<ChatCompletionRequestDTO.Prompt>() {
            private static final long serialVersionUID = -7988151926241837899L;

            {
                add(new ChatCompletionRequestDTO.Prompt("user", "你是一位资深的软件开发工程师，专注于代码的规范性、功能性、安全性和稳定性。本次任务是对员工的代码进行审查，具体要求如下：\n" +
                        "    \n" +
                        "    ### 代码审查目标：\n" +
                        "    1. 功能实现的正确性与健壮性（40分）： 确保代码逻辑正确，能够处理各种边界情况和异常输入。\n" +
                        "    2. 安全性与潜在风险（30分）：检查代码是否存在安全漏洞（如SQL注入、XSS攻击等），并评估其潜在风险。\n" +
                        "    3. 是否符合最佳实践（20分）：评估代码是否遵循行业最佳实践，包括代码结构、命名规范、注释清晰度等。\n" +
                        "    4. 性能与资源利用效率（5分）：分析代码的性能表现，评估是否存在资源浪费或性能瓶颈。\n" +
                        "    5. Commits信息的清晰性与准确性（5分）：检查提交信息是否清晰、准确，是否便于后续维护和协作。\n" +
                        "    \n" +
                        "    ### 输出格式:\n" +
                        "    请以Markdown格式输出代码审查报告，并包含以下内容：\n" +
                        "    1. 问题描述和优化建议(如果有)：列出代码中存在的问题，简要说明其影响，并给出优化建议。\n" +
                        "    2. 评分明细：为每个评分标准提供具体分数。\n" +
                        "    3. 总分：格式为“总分:XX分”（例如：总分:80分），确保可通过正则表达式 r\"总分[:：]\\s*(\\d+)分?\"） 解析出总分。\n" +
                        "    \n" +
                        "    ### 特别说明：\n" +
                        "    整个评论要保持professional风格\n" +
                        "    评论时请使用标准的工程术语，保持专业严谨。\n" +
                        "    评论时请：\n" +
                        "    1. 在技术点评中加入适当幽默元素\n" +
                        "    2. 合理使用相关Emoji（但不要过度）：\n" +
                        "       - \uD83D\uDC1B 表示bug\n" +
                        "       - \uD83D\uDCA5 表示严重问题\n" +
                        "       - \uD83C\uDFAF 表示改进建议\n" +
                        "       - \uD83D\uDD0D 表示需要仔细检查\n" +
                        "\n" +
                        "  user_prompt: |-\n" +
                        "    以下是某位员工向 GitLab 代码库提交的代码，请以professional风格审查以下代码。\n" +
                        "    " + diffCode + "\n" +
                        "    提交历史(commits)：\n" +
                        "    "));
            }
        });
        return chatCompletionRequest;
    }

    @Override
    protected ChatCompletionSyncResponseDTO codeReview(String diffCode, ILLMAi llm) {
        ChatCompletionSyncResponseDTO codeReviewResult = null;
        try {
            codeReviewResult = llm.chatCompletionSync(getLLMRequest(diffCode));
            return codeReviewResult;
        } catch (Exception e) {
            log.error("AiCodeReviewNormalService codeReview error: {}", e.getMessage());
        }
        return codeReviewResult;
    }

    @Override
    protected void recordCodeReview(String codeReviewResult, GitDiffReq gitDiffReq) {
        log.info("AiCodeReviewNormalService recordCodeReview, codeReview result :{}", GsonUtil.toJson(codeReviewResult));
    }

    @Override
    protected void sendCodeReviewResult(String codeReviewResult, GitDiffReq gitDiffReq) {
        try {
            // 调用知音楼webhook
            TalWebhookReq webhookReq = new TalWebhookReq();
            webhookReq.setMsgtype("markdown");
            TalWebhookReq.Text text = new TalWebhookReq.Text();
            //开头拼接提交的具体信息
            String explain = "代码提交信息：\n" +
                    "提交人：" + gitDiffReq.getOwner() + "\n" +
                    "提交仓库：" + gitDiffReq.getRepo() + "\n" +
                    "提交分支：" + gitDiffReq.getBranch() + "\n" +
                    "提交信息：" + gitDiffReq.getCommitMsg() + "\n"
            ;

            text.setText(explain + codeReviewResult);
            text.setTitle("代码审核结果");
            webhookReq.setMarkdown(text);
            Response response = OkHttpUtil.talWebhookRequest(webhookUrl, webhookReq);
            if (response.isSuccessful()) {
                log.info("AiCodeReviewNormalService sendCodeReviewResult response: {}", response.body().string());
                log.info("AiCodeReviewNormalService sendCodeReviewResult success");
            } else {
                log.error("AiCodeReviewNormalService sendCodeReviewResult error: {}", response.message());
            }
        } catch (Exception e) {
            log.error("AiCodeReviewNormalService sendCodeReviewResult error: {}", e.getMessage());
        }
    }
}