package com.example.llmchatbot.repository;

import com.example.llmchatbot.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour accéder aux conversations en base de données
 */
@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    
    // Récupérer les dernières conversations
    List<Conversation> findTop10ByOrderByCreatedAtDesc();
}
