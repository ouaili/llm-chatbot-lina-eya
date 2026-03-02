#!/bin/bash

echo "🚀 Démarrage du Chatbot LLM..."
echo ""

# Vérifier si Java est installé
if ! command -v java &> /dev/null
then
    echo "❌ Java n'est pas installé. Installe Java 17 ou supérieur."
    exit 1
fi

# Vérifier la version de Java
java_version=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | awk -F '.' '{print $1}')
if [ "$java_version" -lt 17 ]; then
    echo "❌ Java 17 ou supérieur est requis. Version actuelle: $java_version"
    exit 1
fi

echo "✅ Java version OK"

# Vérifier si Maven est installé
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven n'est pas installé."
    exit 1
fi

echo "✅ Maven OK"

# Compiler et lancer
echo ""
echo "📦 Compilation du projet..."
mvn clean install -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "🚀 Démarrage de l'application..."
    echo ""
    mvn spring-boot:run
else
    echo "❌ Erreur lors de la compilation"
    exit 1
fi
