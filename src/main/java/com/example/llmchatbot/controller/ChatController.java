package com.example.llmchatbot.controller;

import com.example.llmchatbot.dto.ChatRequest;
import com.example.llmchatbot.dto.ChatResponse;
import com.example.llmchatbot.model.Conversation;
import com.example.llmchatbot.repository.ConversationRepository;
import com.example.llmchatbot.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    private final ChatService chatService;
    private final ConversationRepository repository;

    public ChatController(ChatService chatService, ConversationRepository repository) {
        this.chatService = chatService;
        this.repository = repository;
    }



    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) throws Exception {

        if (request.getMessage() == null || request.getMessage().trim().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body(new ChatResponse("Le message ne peut pas être vide"));
        }

        String reply = chatService.chat(request.getMessage());

        return ResponseEntity.ok(new ChatResponse(reply));
    }


    @GetMapping("/history")
    public ResponseEntity<List<Conversation>> getHistory() {
        List<Conversation> history = repository.findTop10ByOrderByCreatedAtDesc();
        return ResponseEntity.ok(history);
    }


    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("🟢 Chatbot LLM is running!");
    }


    @DeleteMapping("/history")
    public ResponseEntity<String> clearHistory() {
        repository.deleteAll();
        return ResponseEntity.ok("Historique supprimé");
    }
}
