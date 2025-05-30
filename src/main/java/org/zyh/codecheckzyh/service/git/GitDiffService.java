package org.zyh.codecheckzyh.service.git;   // 解决package
// 默认导入lombok，方便日志打印

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.CodeCheckZyhApplication;
import org.zyh.codecheckzyh.dto.git.GitDiffReq;
import org.zyh.codecheckzyh.util.OkHttpUtil;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/27 15:03
 * @Version: 1.0
 */
@Service
public class GitDiffService {
    private static final Logger log = LoggerFactory.getLogger(GitDiffService.class);

    @Value("${github.zyh.token}")
    private String githubToken;

    /**
     * 获取diff
     * @param gitDiffReq
     * @return
     */
    public String diff(GitDiffReq gitDiffReq) {
        try {
            String owner = gitDiffReq.getOwner();
            String repo = gitDiffReq.getRepo();
            String beforeSha = gitDiffReq.getBeforeSha();
            String afterSha = gitDiffReq.getAfterSha();
            String url = "https://api.github.com/repos/" + owner + "/" + repo + "/compare/" + beforeSha + "..." + afterSha;
            Response response = OkHttpUtil.gitDiffRequest(url, githubToken);
            if (!response.isSuccessful()) {
                throw new RuntimeException(response.message());
            }
            String resStr = response.body().string();
            // 使用 Jackson 或 Gson 解析 JSON 响应，这里使用 Jackson 作为示例
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonResponse = objectMapper.readTree(resStr);

            // 获取和解析 `files` 数组（diff 文件列表）
            JsonNode filesNode = jsonResponse.get("files");
            if (filesNode == null || !filesNode.isArray()) {
                throw new RuntimeException("No file changes found in the diff response");
            }

            // 拼接所有 diff 信息
            StringBuilder allDiffs = new StringBuilder();

            // 遍历 `files` 提取具体的 diff 内容
            for (JsonNode fileNode : filesNode) {
                String filename = fileNode.get("filename").asText(); // 变更文件名称
                String status = fileNode.get("status").asText();     // 文件变更状态（例如 added、modified、removed）
                JsonNode patchNode = fileNode.get("patch");          // diff 内容

                allDiffs.append("Filename: ").append(filename).append("\n");  // 添加文件名称
                allDiffs.append("Status: ").append(status).append("\n");      // 添加文件状态

                if (patchNode != null) {
                    allDiffs.append("Diff:\n").append(patchNode.asText());    // 添加具体的 diff 内容
                } else {
                    allDiffs.append("No diff content for this file.\n");      // 如果没有 diff，则提示
                }
                allDiffs.append("----------------------\n");                 // 添加分隔符
            }

            // 转换为最终的字符串
            String resultDiff = allDiffs.toString();
            System.out.println(resultDiff);

            return resultDiff;
        } catch (Exception e) {
            log.error("Git Diff error: {}", e.getMessage());
        }
        return null;
    }


    /**
     * 上传github日志仓库
     */

}