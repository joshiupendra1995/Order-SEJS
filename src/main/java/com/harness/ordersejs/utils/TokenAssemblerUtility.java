package com.harness.ordersejs.utils;

public class TokenAssemblerUtility {

    private boolean firstToken = true;

    public String append(String token) {
        if (token == null || token.isBlank()) {
            return "";
        }

        StringBuilder out = new StringBuilder();

        // Add space ONLY when needed
        if (!firstToken && needsLeadingSpace(token)) {
            out.append(" ");
        }

        out.append(token);
        firstToken = false;

        return out.toString();
    }

    private boolean needsLeadingSpace(String token) {
        // No space before punctuation
        return !token.matches("[.,!?;:]");
    }
}

