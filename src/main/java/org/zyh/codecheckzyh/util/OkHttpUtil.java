package org.zyh.codecheckzyh.util;

import okhttp3.*;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;

import java.io.IOException;

public class OkHttpUtil {

    public static Response chatRequest(String url, String key, ChatCompletionRequestDTO chatDto) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, GsonUtil.toJson(chatDto));
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", "Bearer " + key)
                .build();
        return client.newCall(request).execute();

    }
}
