package com.workflowmanager.util;

/**
 * Concrete {@link DataProcessor} that masks a configurable set of
 * sensitive keywords in text records (e.g. simple PII redaction).
 * <p>
 * Used alongside {@link TextNormalizationProcessor} to show that
 * different processors can be plugged into the same workflow step
 * without changing any calling code (POLYMORPHISM).
 */
public class KeywordMaskingProcessor implements DataProcessor<String, String> {

    private final String[] sensitiveKeywords;

    public KeywordMaskingProcessor(String... sensitiveKeywords) {
        this.sensitiveKeywords = sensitiveKeywords;
    }

    @Override
    public String process(String input) {
        if (input == null) {
            return "";
        }
        String result = input;
        for (String keyword : sensitiveKeywords) {
            result = result.replaceAll("(?i)" + keyword, "****");
        }
        return result;
    }
}
