package org.zyh.codecheckzyh.service.llm;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionSyncResponseDTO;

/**
 * @Description: openai服务实现类
 * @author: zhouyanhuang
 * @date: 2025/5/23 20:20
 * @Version: 1.0
 */
@Slf4j
@Service
public class OpenAiServiceImpl implements ILLMAi {

    @Override
    public ChatCompletionSyncResponseDTO chatCompletionSync(ChatCompletionRequestDTO requestDTO) {
        return null;
    }
}