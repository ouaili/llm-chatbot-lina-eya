package com.example.llmchatbot.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * DTO pour recevoir les messages du client
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
    
    private String message;
}
