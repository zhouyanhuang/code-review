package org.zyh.codecheckzyh.service.llm;   // 解决package
// 默认导入lombok，方便日志打印

import jakarta.annotation.PostConstruct;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;
import org.zyh.codecheckzyh.util.GsonUtil;
import org.zyh.codecheckzyh.util.OkHttpUtil;

/**
 * @Description: openai服务实现类
 * @author: zhouyanhuang
 * @date: 2025/5/23 20:20
 * @Version: 1.0
 */
@Service
public class OpenAiServiceImpl implements ILLMAi {

    private static final Logger log = LoggerFactory.getLogger(OpenAiServiceImpl.class);

    @Value("llm.openai.url")
    private String url;
    @Value("llm.openai.key")
    private String key;

    @PostConstruct
    public void init() {
        ChatCompletionRequestDTO chatCompletionRequestDTO = new ChatCompletionRequestDTO();
        chatCompletionRequestDTO.setModel("123");

    }

    @Override
    public ChatCompletionSyncResponseDTO chatCompletionSync(ChatCompletionRequestDTO requestDTO) {
        try {
            Response response = OkHttpUtil.chatRequest(url, key, requestDTO);
            if (!response.isSuccessful()) {
                throw new RuntimeException(response.message());
            }
            String resStr = response.body().string();
            return GsonUtil.fromJson(resStr, ChatCompletionSyncResponseDTO.class);
        } catch (Exception e) {
            log.error("OpenAi Chat error: {}", e.getMessage());
        }
        return null;
    }
}