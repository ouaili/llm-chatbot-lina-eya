package com.example.llmchatbot.service;

import com.example.llmchatbot.model.Conversation;
import com.example.llmchatbot.repository.ConversationRepository;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ChatService {

    private final OllamaService aiService;
    private final WeatherService weatherService;
    private final ConversationRepository repo;

    public ChatService(OllamaService aiService,
                       WeatherService weatherService,
                       ConversationRepository repo) {
        this.aiService = aiService;
        this.weatherService = weatherService;
        this.repo = repo;
    }

    public String chat(String message) throws Exception {

        if (!aiService.isConfigured()) {
            return "Ollama n'est pas démarré.";
        }

        String finalMessage = message;

        if (isWeatherRequest(message)) {
            String city = extractCity(message);
            String weather = weatherService.getWeather(city);

            finalMessage = message + "\n\nInfos météo:\n" + weather;
        }

        String response = aiService.ask(finalMessage);
        save(message, response);

        return response;
    }

    private boolean isWeatherRequest(String message) {
        String msg = message.toLowerCase();

        return msg.contains("meteo")
                || msg.contains("météo")
                || msg.contains("temps")
                || msg.contains("temperature")
                || msg.contains("pluie")
                || msg.contains("soleil");
    }

    private String extractCity(String message) {

        String lower = message.toLowerCase();

        String[] cities = {
                "tunis", "sfax", "sousse", "paris", "londres"
        };

        for (String city : cities) {
            if (lower.contains(city)) {
                return capitalize(city);
            }
        }

        Pattern p = Pattern.compile("(?:a|à|de|dans)\\s+([A-Za-zÀ-ÿ]+)");
        Matcher m = p.matcher(message);

        if (m.find()) {
            return capitalize(m.group(1));
        }

        return "Tunis";
    }

    private String capitalize(String value) {
        return value.substring(0, 1).toUpperCase() + value.substring(1).toLowerCase();
    }

    private void save(String question, String answer) {
        Conversation c = new Conversation();
        c.setQuestion(question);
        c.setAnswer(answer);
        repo.save(c);
    }

    public String getHistory() {

        var list = repo.findTop10ByOrderByCreatedAtDesc();

        if (list.isEmpty()) {
            return "Aucune conversation.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = list.size() - 1; i >= 0; i--) {
            Conversation c = list.get(i);
            sb.append("Q: ")
              .append(c.getQuestion())
              .append("\nR: ")
              .append(c.getAnswer())
              .append("\n\n");
        }

        return sb.toString();
    }
}