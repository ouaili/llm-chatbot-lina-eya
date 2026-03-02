# 📁 STRUCTURE COMPLÈTE DU PROJET

## Vue d'ensemble

```
llm-chatbot/
├── 📄 pom.xml                          # Configuration Maven
├── 📄 README.md                        # Documentation complète
├── 📄 QUICKSTART.md                    # Guide de démarrage rapide
├── 📄 STRUCTURE.md                     # Ce fichier
├── 📄 .gitignore                       # Fichiers à ignorer par Git
├── 📄 start.sh                         # Script de démarrage (Linux/Mac)
├── 📄 test-requests.http              # Tests API (IntelliJ HTTP Client)
├── 📄 chat-interface.html             # Interface web de test
│
└── src/main/
    ├── java/com/example/llmchatbot/
    │   ├── 📄 LlmChatbotApplication.java       # ⭐ CLASSE PRINCIPALE
    │   │
    │   ├── config/
    │   │   └── 📄 RestTemplateConfig.java      # Configuration HTTP client
    │   │
    │   ├── controller/
    │   │   └── 📄 ChatController.java          # 🌐 API REST endpoints
    │   │
    │   ├── service/
    │   │   ├── 📄 ChatService.java             # 🧠 Logique métier
    │   │   ├── 📄 OpenAIService.java           # 🤖 Client OpenAI
    │   │   └── 📄 WeatherService.java          # 🌦️ Client météo
    │   │
    │   ├── dto/
    │   │   ├── 📄 ChatRequest.java             # 📥 DTO requête
    │   │   └── 📄 ChatResponse.java            # 📤 DTO réponse
    │   │
    │   ├── model/
    │   │   └── 📄 Conversation.java            # 💾 Entité JPA
    │   │
    │   └── repository/
    │       └── 📄 ConversationRepository.java  # 🗄️ Accès base de données
    │
    └── resources/
        └── 📄 application.properties           # ⚙️ Configuration app
```

---

## 📋 Description des fichiers

### 🎯 Fichiers principaux

| Fichier | Rôle | Importance |
|---------|------|------------|
| `pom.xml` | Gestion des dépendances Maven | ⭐⭐⭐ |
| `LlmChatbotApplication.java` | Point d'entrée de l'application | ⭐⭐⭐ |
| `application.properties` | Configuration (clés API, BDD) | ⭐⭐⭐ |

### 🌐 Couche API (Controller)

| Fichier | Endpoints |
|---------|-----------|
| `ChatController.java` | `POST /api/chat`<br>`GET /api/chat/history`<br>`GET /api/chat/ping`<br>`DELETE /api/chat/history` |

### 🧠 Couche Métier (Service)

| Fichier | Responsabilité |
|---------|----------------|
| `ChatService.java` | Orchestration des conversations + détection météo |
| `OpenAIService.java` | Communication avec l'API OpenAI GPT |
| `WeatherService.java` | Récupération données météo OpenWeatherMap |

### 💾 Couche Données

| Fichier | Type | Utilisation |
|---------|------|-------------|
| `Conversation.java` | Entité JPA | Modèle de données pour l'historique |
| `ConversationRepository.java` | Repository | Interface d'accès à la BDD |

### 📦 DTOs (Data Transfer Objects)

| Fichier | Direction | Format |
|---------|-----------|--------|
| `ChatRequest.java` | Client → Serveur | `{"message": "..."}` |
| `ChatResponse.java` | Serveur → Client | `{"reply": "..."}` |

### ⚙️ Configuration

| Fichier | Contenu |
|---------|---------|
| `RestTemplateConfig.java` | Bean RestTemplate pour appels HTTP |
| `application.properties` | Configuration Spring Boot + clés API |

---

## 🔧 Fichiers de support

| Fichier | Utilité |
|---------|---------|
| `README.md` | Documentation complète du projet |
| `QUICKSTART.md` | Guide de démarrage en 3 étapes |
| `test-requests.http` | Tests API prêts à l'emploi |
| `chat-interface.html` | Interface web de test |
| `start.sh` | Script de lancement automatique |
| `.gitignore` | Exclusions Git |

---

## 📊 Statistiques

- **Total fichiers Java** : 9
- **Total lignes de code** : ~800
- **Dépendances Maven** : 6
- **Endpoints API** : 4
- **Technologies** : Spring Boot, JPA, H2, OkHttp, Jackson, Lombok

---

## 🔄 Flux de données

```
1. Client (curl/Postman/HTML)
   ↓
2. ChatController (API REST)
   ↓
3. ChatService (Logique métier)
   ↓ (si météo détectée)
4. WeatherService → OpenWeatherMap API
   ↓
5. OpenAIService → OpenAI API
   ↓
6. ConversationRepository → Base H2
   ↓
7. Réponse JSON au client
```

---

## ✅ Checklist avant de lancer

- [ ] Java 17+ installé
- [ ] Maven installé
- [ ] Clé OpenAI configurée dans `application.properties`
- [ ] Clé OpenWeatherMap configurée dans `application.properties`
- [ ] Port 8080 disponible

---

## 🚀 Commandes essentielles

```bash
# Compiler
mvn clean install

# Lancer
mvn spring-boot:run

# Ou avec le script
./start.sh

# Tester
curl http://localhost:8080/api/chat/ping
```

---

**Projet créé avec ❤️**
