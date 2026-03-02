package com.example.llmchatbot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getWeather(String city) {

        String url = apiUrl + "?q=" + city +
                "&appid=" + apiKey +
                "&units=metric&lang=fr";

        try {

            String response = restTemplate.getForObject(url, String.class);

            if (response == null) {
                return "Pas de données pour " + city;
            }

            JsonNode root = mapper.readTree(response);

            String description = root.get("weather").get(0).get("description").asText();
            double temp = root.get("main").get("temp").asDouble();
            double feels = root.get("main").get("feels_like").asDouble();
            int humidity = root.get("main").get("humidity").asInt();
            double wind = root.get("wind").get("speed").asDouble();

            return "Météo à " + city + "\n"
                    + "Conditions : " + description + "\n"
                    + "Température : " + temp + "°C\n"
                    + "Ressenti : " + feels + "°C\n"
                    + "Humidité : " + humidity + "%\n"
                    + "Vent : " + wind + " m/s";

        } catch (Exception e) {
            return "Erreur météo pour " + city;
        }
    }
}