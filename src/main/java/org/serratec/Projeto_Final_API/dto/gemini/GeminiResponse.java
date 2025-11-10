package org.serratec.Projeto_Final_API.dto.gemini;

import java.util.List;
import java.util.Optional;

public record GeminiResponse(List<Candidate> candidates) {

    public Optional<String> getFirstCandidateText() {
        if (candidates == null || candidates.isEmpty()) {
            return Optional.empty();
        }

        var parts = candidates.get(0).content().parts();
        if (parts == null || parts.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(parts.get(0).text());
    }
}
