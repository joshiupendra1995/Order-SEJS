package com.harness.ordersejs.common;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;

import java.util.Map;

@Component
public class OllamaClient {

    private final WebClient client =
            WebClient.create("http://localhost:11434");

    public Mono<JsonNode> explain(String context) {
        String prompt = """
                You are a Java performance engineer.
                Explain WHY this service is slow or unstable
                using the runtime observations below.
                
                """ + context;

        return client.post()
                .uri("/api/generate")
                .bodyValue(Map.of(
                        "model", "llama3",
                        "prompt", prompt,
                        "stream", false
                ))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }
}

