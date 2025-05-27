package org.zyh.codecheckzyh.util;

import okhttp3.*;
import org.zyh.codecheckzyh.dto.llm.ChatCompletionRequestDTO;
import org.zyh.codecheckzyh.dto.tal.TalWebhookReq;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class OkHttpUtil {

    public static Response chatRequest(String url, String key, ChatCompletionRequestDTO chatDto) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .readTimeout(60, TimeUnit.SECONDS)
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

    public static Response gitDiffRequest(String url, String githubToken) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        Request request = new Request.Builder()
                .url(url)
                .method("GET", null)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/vnd.github.v3+json")
                .addHeader("Authorization", "token " + githubToken)
                .build();
        return client.newCall(request).execute();

    }

    public static Response talWebhookRequest(String url, TalWebhookReq webhookReq) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, GsonUtil.toJson(webhookReq));
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .build();
        return client.newCall(request).execute();

    }
}
