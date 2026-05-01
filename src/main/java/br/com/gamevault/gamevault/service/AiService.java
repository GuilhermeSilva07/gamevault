package br.com.gamevault.gamevault.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AiService {

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public AiService() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public String searchDeveloperInfo(String developerName) {
        try {
            String requestBody = buildRequestBody(developerName);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            return extractTextFromResponse(response.body());

        } catch (Exception e) {
            return "⚠ Error connecting to Groq AI: " + e.getMessage();
        }
    }

    private String buildRequestBody(String developerName) {
        String prompt = String.format(
                "Tell me about the game developer '%s'. Include: " +
                        "founding year, country of origin, most famous games, " +
                        "company size (Indie/AA/AAA), and any interesting facts. " +
                        "Keep it concise, around 5 sentences.",
                developerName
        );

        return String.format("""
            {
                "model": "llama-3.3-70b-versatile",
                "messages": [
                    {
                        "role": "user",
                        "content": "%s"
                    }
                ]
            }
            """, prompt.replace("\"", "\\\""));
    }

    private String extractTextFromResponse(String responseBody) {
        try {
            JsonNode root = objectMapper.readTree(responseBody);
            return root
                    .path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();
        } catch (Exception e) {
            return "⚠ Error parsing Groq response.";
        }
    }
}