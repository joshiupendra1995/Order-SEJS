package com.harness.ordersejs.common;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ExplanationContextBuilder {

    public String build(Map<String, Object> s) {
        return """
                Runtime Observations:
                
                - Heap usage: %d MB out of %d MB
                - Thread count: %d
                - CPU load: %.2f
                
                Behavioral Notes:
                - Blocking calls detected in request thread
                - High short-lived memory allocations during order creation
                """.formatted(
                s.get("heapUsedMB"),
                s.get("heapMaxMB"),
                s.get("threadCount"),
                s.get("cpuLoad")
        );
    }
}

