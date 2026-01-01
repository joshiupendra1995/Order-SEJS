package com.harness.ordersejs.common;

import com.harness.ordersejs.utils.TokenAssemblerUtility;
import jakarta.annotation.PostConstruct;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Component
public class OllamaStreamingClient {

    private final WebClient webClientStream =
            WebClient.builder()
                    .baseUrl("http://localhost:11434")
                    .build();

    @PostConstruct
    public void warmUp() {
        webClientStream.post()
                .uri("/api/generate")
                .bodyValue(Map.of(
                        "model", "llama3",
                        "prompt", "Warm up",
                        "stream", false
                ))
                .retrieve()
                .bodyToMono(String.class)
                .subscribe();
    }

    public Flux<String> streamExplanation(String context) {
        TokenAssemblerUtility assembler = new TokenAssemblerUtility();
        String prompt = """
                You are a JVM performance engineer.
                
                Analyze the runtime snapshot below and explain the behavior.
                
                Rules:
                - Respond in clear paragraphs
                - Use line breaks between sections
                - Do NOT use markdown
                - Do NOT use bullet symbols
                - Keep sentences short
                """ + context;

        return webClientStream.post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(Map.of(
                        "model", "llama3",
                        "prompt", prompt,
                        "stream", true
                ))
                .exchangeToFlux(response ->
                        response.bodyToFlux(String.class)
                )
                .map(this::extractToken)
                .map(assembler::append)
                .filter(text -> !text.isBlank());
    }

    private String extractToken(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(json);
            return node.path("response").asText("");
        } catch (Exception e) {
            return "";
        }
    }
}

