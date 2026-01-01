package com.harness.ordersejs.controller;

import com.harness.ordersejs.common.ExplanationContextBuilder;
import com.harness.ordersejs.common.OllamaClient;
import com.harness.ordersejs.common.RuntimeSignalCollector;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/api")
public class SelfExplainController {

    private final RuntimeSignalCollector collector;
    private final ExplanationContextBuilder contextBuilder;
    private final OllamaClient ollama;

    @GetMapping("/self-explain")
    public Mono<JsonNode> explain() {
        var signals = collector.collect();
        var context = contextBuilder.build(signals);
        return ollama.explain(context).map(x-> x.get("response"));
    }
}

