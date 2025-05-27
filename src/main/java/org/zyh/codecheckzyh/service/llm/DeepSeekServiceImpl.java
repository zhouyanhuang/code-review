package org.zyh.codecheckzyh.service.llm;   // 解决package
// 默认导入lombok，方便日志打印

import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;
import org.zyh.codecheckzyh.util.GsonUtil;
import org.zyh.codecheckzyh.util.OkHttpUtil;


@Service
public class DeepSeekServiceImpl implements ILLMAi {

    @Value("${llm.deepseek.url}")
    private String url;
    @Value("${llm.deepseek.key}")
    private String key;

    private static final Logger log = LoggerFactory.getLogger(DeepSeekServiceImpl.class);

    @Override
    public ChatCompletionSyncResponseDTO chatCompletionSync(ChatCompletionRequestDTO requestDTO){
        try {
            Response response = OkHttpUtil.chatRequest(url, key, requestDTO);
            if (!response.isSuccessful()) {
                throw new RuntimeException(response.message());
            }
            String resStr = response.body().string();
            return GsonUtil.fromJson(resStr, ChatCompletionSyncResponseDTO.class);
        } catch (Exception e) {
            log.error("DeepSeek Chat error: {}", e.getMessage());
        }
        return null;
    }
}