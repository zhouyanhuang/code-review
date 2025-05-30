package org.zyh.codecheckzyh.controller;   // 解决package
// 默认导入lombok，方便日志打印

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zyh.codecheckzyh.CodeCheckZyhApplication;
import org.zyh.codecheckzyh.dto.ResponseEntity;
import org.zyh.codecheckzyh.dto.git.GitDiffReq;
import org.zyh.codecheckzyh.service.codereview.AiCodeReviewNormalService;
import org.zyh.codecheckzyh.util.GsonUtil;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/23 15:49
 * @Version: 1.0
 */
@RequestMapping("/code/review")
@RestController
public class AiCodeReviewController {
    @Autowired
    private AiCodeReviewNormalService aiCodeReviewNormalService;

    private static final Logger log = LoggerFactory.getLogger(AiCodeReviewController.class);

    @RequestMapping("/java/normal")
    public ResponseEntity<Object> javaNormal(@RequestBody String payload) {
        log.info("payload:{}", payload);
        if (payload == null) {
            return null;
        }
        try {
            // 获取payload
            // 解析 GitHub Webhook JSON 数据
            JsonNode rootNode = new ObjectMapper().readTree(payload);

            // 获取 before 和 after 的 SHA 值
            String beforeSha = rootNode.get("before").asText();
            String afterSha = rootNode.get("after").asText();
            JsonNode repositoryNode = rootNode.get("repository");
            String owner = repositoryNode.get("owner").get("name").asText();
            String repo = repositoryNode.get("name").asText();
            // 获取变更分支和提交信息
            String branch = rootNode.get("ref").asText();
            String commitMessage = rootNode.get("head_commit").get("message").asText();
            GitDiffReq gitDiffReq = new GitDiffReq();
            gitDiffReq.setOwner(owner);
            gitDiffReq.setRepo(repo);
            gitDiffReq.setBeforeSha(beforeSha);
            gitDiffReq.setAfterSha(afterSha);
            gitDiffReq.setBranch(branch);
            gitDiffReq.setCommitMsg(commitMessage);
            log.info("gitDiffReq:{}", GsonUtil.toJson(gitDiffReq));
            aiCodeReviewNormalService.exec(gitDiffReq);
            // 调用ai代码审核服务
            // 返回结果
        } catch (Exception e) {
            log.error("OpenAi Chat error: {}", e.getMessage());
        }
        return null;
    }
}