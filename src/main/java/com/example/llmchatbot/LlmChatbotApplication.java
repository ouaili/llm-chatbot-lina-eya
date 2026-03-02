package com.example.llmchatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot
 * Point d'entrée du chatbot LLM
 */
@SpringBootApplication
public class LlmChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(LlmChatbotApplication.class, args);
        System.out.println("\n🚀 Chatbot LLM démarré sur http://localhost:8080");
        System.out.println("📊 Console H2 disponible sur http://localhost:8080/h2-console");
        System.out.println("💬 Endpoint API : POST http://localhost:8080/api/chat\n");
    }
}
