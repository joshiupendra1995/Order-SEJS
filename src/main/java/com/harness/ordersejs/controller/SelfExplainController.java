package com.harness.ordersejs.controller;

import com.harness.ordersejs.common.ExplanationContextBuilder;
import com.harness.ordersejs.common.OllamaClient;
import com.harness.ordersejs.common.OllamaStreamingClient;
import com.harness.ordersejs.common.RuntimeSignalCollector;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/api")
public class SelfExplainController {

    private final RuntimeSignalCollector collector;
    private final ExplanationContextBuilder contextBuilder;
    private final OllamaClient ollamaClient;
    private final OllamaStreamingClient ollamaStreamingClient;

    @GetMapping("/self-explain")
    public Mono<JsonNode> explain() {
        var signals = collector.collect();
        var context = contextBuilder.build(signals);
        return ollamaClient.explain(context).map(x-> x.get("response"));
    }

    @GetMapping(value = "/self-explain/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> explainStream() {

        var signals = collector.collect();
        var context = contextBuilder.build(signals);

        return ollamaStreamingClient.streamExplanation(context);
    }
}

