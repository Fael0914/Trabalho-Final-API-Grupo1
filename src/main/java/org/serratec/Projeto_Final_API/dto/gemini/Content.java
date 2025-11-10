package org.serratec.Projeto_Final_API.dto.gemini;

import java.util.List;

public record Content(List<Part> parts) {

    // Construtor auxiliar para facilitar
    public static Content from(String text) {
        return new Content(List.of(new Part(text)));
    }
}