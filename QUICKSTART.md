# 🚀 GUIDE DE DÉMARRAGE RAPIDE

## ⚡ En 3 étapes

### 1️⃣ Configure tes clés API

Édite le fichier `src/main/resources/application.properties` :

```properties
openai.api.key=sk-proj-TA_VRAIE_CLE_OPENAI
weather.api.key=TA_VRAIE_CLE_OPENWEATHER
```

**Où obtenir les clés ?**
- OpenAI : https://platform.openai.com/api-keys
- OpenWeather : https://openweathermap.org/api

### 2️⃣ Lance l'application

**Option A - Script automatique (Linux/Mac):**
```bash
./start.sh
```

**Option B - Commandes manuelles:**
```bash
mvn clean install
mvn spring-boot:run
```

**Option C - Depuis IntelliJ IDEA:**
- Ouvre le projet
- Clique droit sur `LlmChatbotApplication.java`
- Sélectionne "Run"

### 3️⃣ Teste l'API

**Avec cURL:**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Quel temps fait-il à Tunis?"}'
```

**Avec Postman:**
- POST `http://localhost:8080/api/chat`
- Body : `{"message": "Bonjour!"}`

**Avec le fichier test-requests.http:**
- Ouvre `test-requests.http` dans IntelliJ
- Clique sur les flèches vertes pour exécuter les requêtes

---

## 📌 URLs importantes

- **API Chat** : http://localhost:8080/api/chat
- **Historique** : http://localhost:8080/api/chat/history
- **Ping** : http://localhost:8080/api/chat/ping
- **Console H2** : http://localhost:8080/h2-console

---

## 🎯 Exemples de questions

```
"Bonjour!"
"Quel temps fait-il à Tunis?"
"Explique-moi Spring Boot"
"Quelle est la météo à Paris?"
"Raconte-moi une blague"
```

---

## ❓ Problèmes courants

### Port 8080 déjà utilisé
Change le port dans `application.properties`:
```properties
server.port=9090
```

### Erreur "Clé API invalide"
- Vérifie que ta clé OpenAI est correcte
- Elle doit commencer par `sk-proj-`

### Maven ne compile pas
```bash
mvn clean
mvn install -U
```

---

## 📖 Documentation complète

Voir `README.md` pour plus de détails.

---

**Bon codage! 🚀**
