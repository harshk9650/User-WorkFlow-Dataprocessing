package com.workflowmanager.util;

/**
 * Concrete {@link DataProcessor} that trims, lower-cases, and
 * collapses whitespace in a piece of raw text.
 */
public class TextNormalizationProcessor implements DataProcessor<String, String> {

    @Override
    public String process(String input) {
        if (input == null) {
            return "";
        }
        return input.trim()
                .toLowerCase()
                .replaceAll("\\s+", " ");
    }
}
