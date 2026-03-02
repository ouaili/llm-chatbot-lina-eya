package com.example.llmchatbot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class OllamaService {

    private final OkHttpClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    private static final String URL = "http://localhost:11434/api/generate";
    private static final String MODEL = "llama3.2";

    public OllamaService() {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .build();
    }

    public String ask(String prompt) throws Exception {

        Map<String, Object> body = new HashMap<>();
        body.put("model", MODEL);

        String fullPrompt = "Tu réponds en français.\n\n" + prompt;

        body.put("prompt", fullPrompt);
        body.put("stream", false);

        String json = mapper.writeValueAsString(body);

        Request request = new Request.Builder()
                .url(URL)
                .post(RequestBody.create(
                        json,
                        MediaType.parse("application/json")
                ))
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new IOException("Erreur Ollama : " + response.code());
            }

            String result = response.body().string();
            JsonNode root = mapper.readTree(result);

            return root.get("response").asText();
        }
    }

    public boolean isConfigured() {

        Request request = new Request.Builder()
                .url("http://localhost:11434/api/tags")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            return response.isSuccessful();
        } catch (Exception e) {
            return false;
        }
    }
}