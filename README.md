# 🤖 Chatbot LLM avec API Météo

Un chatbot intelligent utilisant **OpenAI GPT-4o-mini** et **OpenWeatherMap API**, développé avec **Spring Boot**.

## 📋 Fonctionnalités

✅ Conversations intelligentes avec GPT-4o-mini  
✅ Intégration météo en temps réel  
✅ Historique des conversations en base H2  
✅ API REST complète  
✅ Détection automatique des demandes météo  

---

## 🚀 Installation

### Prérequis
- **Java 17** ou supérieur
- **Maven 3.6+**
- Compte **OpenAI** ([platform.openai.com](https://platform.openai.com))
- Compte **OpenWeatherMap** ([openweathermap.org](https://openweathermap.org/api))

### 1️⃣ Cloner le projet
```bash
cd llm-chatbot
```

### 2️⃣ Configurer les clés API

Édite `src/main/resources/application.properties` :

```properties
# OpenAI
openai.api.key=sk-proj-VOTRE_CLE_OPENAI

# OpenWeatherMap
weather.api.key=VOTRE_CLE_OPENWEATHER
```

#### Comment obtenir les clés ?

**OpenAI:**
1. Va sur [platform.openai.com/api-keys](https://platform.openai.com/api-keys)
2. Connecte-toi ou créer un compte
3. Clique sur "Create new secret key"
4. Copie la clé (format: `sk-proj-...`)

**OpenWeatherMap:**
1. Va sur [openweathermap.org/api](https://openweathermap.org/api)
2. Créer un compte gratuit
3. Va dans "API keys"
4. Copie ta clé

### 3️⃣ Compiler et lancer

```bash
# Compiler
mvn clean install

# Lancer l'application
mvn spring-boot:run
```

✅ **L'application démarre sur** : `http://localhost:8080`

---

## 📡 API Endpoints

### 1. Envoyer un message au chatbot
```http
POST http://localhost:8080/api/chat
Content-Type: application/json

{
  "message": "Quel temps fait-il à Tunis?"
}
```

**Réponse:**
```json
{
  "reply": "À Tunis, il fait actuellement 18°C avec un ciel dégagé..."
}
```

### 2. Récupérer l'historique
```http
GET http://localhost:8080/api/chat/history
```

### 3. Tester l'API
```http
GET http://localhost:8080/api/chat/ping
```

### 4. Supprimer l'historique
```http
DELETE http://localhost:8080/api/chat/history
```

---

## 🧪 Tests avec cURL

```bash
# Test simple
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Bonjour!"}'

# Test météo
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Quel temps fait-il à Paris?"}'

# Récupérer l'historique
curl http://localhost:8080/api/chat/history
```

---

## 🧪 Tests avec Postman

1. Créer une nouvelle requête POST
2. URL: `http://localhost:8080/api/chat`
3. Headers: `Content-Type: application/json`
4. Body (raw JSON):
```json
{
  "message": "Explique-moi Spring Boot"
}
```

---

## 📊 Console H2 (Base de données)

Accède à la console H2 : [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**Paramètres de connexion:**
- JDBC URL: `jdbc:h2:mem:chatdb`
- Username: `sa`
- Password: *(laisser vide)*

**Requête SQL pour voir les conversations:**
```sql
SELECT * FROM conversations ORDER BY created_at DESC;
```

---

## 📁 Structure du projet

```
llm-chatbot/
├── pom.xml
├── src/main/
│   ├── java/com/example/llmchatbot/
│   │   ├── LlmChatbotApplication.java      # Main
│   │   ├── config/
│   │   │   └── RestTemplateConfig.java     # Config HTTP
│   │   ├── controller/
│   │   │   └── ChatController.java         # API REST
│   │   ├── service/
│   │   │   ├── ChatService.java            # Logique métier
│   │   │   ├── OpenAIService.java          # Client OpenAI
│   │   │   └── WeatherService.java         # Client météo
│   │   ├── dto/
│   │   │   ├── ChatRequest.java            # DTO requête
│   │   │   └── ChatResponse.java           # DTO réponse
│   │   ├── model/
│   │   │   └── Conversation.java           # Entité JPA
│   │   └── repository/
│   │       └── ConversationRepository.java # DAO
│   └── resources/
│       └── application.properties          # Configuration
```

---

## 🔧 Configuration avancée

### Changer le port
Dans `application.properties`:
```properties
server.port=9090
```

### Modifier le modèle OpenAI
Dans `OpenAIService.java`:
```java
body.put("model", "gpt-4");  // ou "gpt-3.5-turbo"
```

### Augmenter la limite de tokens
Dans `OpenAIService.java`:
```java
body.put("max_tokens", 1500);
```

---

## 🐛 Dépannage

### Erreur "Clé API invalide"
- Vérifie que ta clé OpenAI est correcte
- Assure-toi qu'elle commence par `sk-proj-`

### Erreur 429 (quota dépassé)
- Ton compte OpenAI a atteint sa limite
- Attends ou recharge ton compte

### Météo ne fonctionne pas
- Vérifie ta clé OpenWeatherMap
- Assure-toi que le nom de la ville est correct

### Port 8080 déjà utilisé
```bash
# Trouver le processus
lsof -i :8080

# Tuer le processus
kill -9 <PID>
```

---

## 📝 Exemples de questions

```
"Bonjour, comment ça va?"
"Explique-moi Spring Boot"
"Quel temps fait-il à Tunis?"
"Quelle est la météo à Paris?"
"Raconte-moi une blague"
"Comment fonctionne l'IA?"
```

---

## 🛠️ Technologies utilisées

- **Spring Boot 3.2.2** - Framework Java
- **Spring Data JPA** - Persistance
- **H2 Database** - Base de données en mémoire
- **Lombok** - Réduction du boilerplate
- **OkHttp** - Client HTTP pour OpenAI
- **Jackson** - Parsing JSON
- **OpenAI API** - Intelligence artificielle
- **OpenWeatherMap API** - Données météo

---

## 📄 Licence

Ce projet est libre d'utilisation à des fins éducatives.

---

## 👨‍💻 Auteur

Développé avec ❤️ pour apprendre Spring Boot et l'intégration d'APIs LLM.

---

## 🎯 Améliorations possibles

- [ ] Frontend React/Vue.js
- [ ] Authentification JWT
- [ ] Support multi-utilisateurs
- [ ] Mémoire de conversation (contexte)
- [ ] Support d'autres APIs (news, traduction, etc.)
- [ ] Déploiement sur Heroku/AWS
- [ ] Tests unitaires
- [ ] Docker containerization

---

**Bon codage! 🚀**
