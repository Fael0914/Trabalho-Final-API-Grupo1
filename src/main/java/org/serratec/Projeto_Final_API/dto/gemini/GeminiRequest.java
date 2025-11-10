package org.serratec.Projeto_Final_API.dto.gemini;
import java.util.List;

public record GeminiRequest(List<Content> contents) {

    public static GeminiRequest from(String prompt) {
        return new GeminiRequest(List.of(Content.from(prompt)));
    }
}
