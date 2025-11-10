package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.dto.gemini.GeminiRequest;
import org.serratec.Projeto_Final_API.dto.gemini.GeminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class GeminiService {

    private final WebClient webClient;
    private final String apiKey;
    private final String apiUrl;

    /**
     * Construtor que injeta o WebClient e os valores do application.properties
     */
    public GeminiService(WebClient.Builder webClientBuilder,
                         @Value("${google.gemini.api.key}") String apiKey,
                         @Value("${google.gemini.api.url}") String apiUrl) {
        this.webClient = webClientBuilder.baseUrl(apiUrl).build();
        this.apiKey = apiKey;
        this.apiUrl = apiUrl;
    }

    /**
     * Envia um prompt de texto para o Gemini e retorna a resposta.
     */
    public String generateContent(String promptText) {

        GeminiRequest requestBody = GeminiRequest.from(promptText);

        try {
            GeminiResponse response = webClient.post()
                    .uri(uriBuilder -> uriBuilder.queryParam("key", this.apiKey).build())
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .block();

            return response.getFirstCandidateText()
                    .orElse("Erro: O Gemini não retornou um texto válido.");

        } catch (Exception e) {
            System.err.println("Erro ao chamar a API do Gemini: " + e.getMessage());
            return "Erro ao contatar o assistente. Tente novamente.";
        }
    }
}