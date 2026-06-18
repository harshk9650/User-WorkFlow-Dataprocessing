package com.workflowmanager;

import com.workflowmanager.util.KeywordMaskingProcessor;
import com.workflowmanager.util.TextNormalizationProcessor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DataProcessorTest {

    @Test
    void textNormalizationTrimsAndLowercases() {
        TextNormalizationProcessor processor = new TextNormalizationProcessor();
        String result = processor.process("   Hello   WORLD  ");

        assertEquals("hello world", result);
    }

    @Test
    void textNormalizationHandlesNull() {
        TextNormalizationProcessor processor = new TextNormalizationProcessor();
        assertEquals("", processor.process(null));
    }

    @Test
    void keywordMaskingRedactsSensitiveWords() {
        KeywordMaskingProcessor processor = new KeywordMaskingProcessor("phone", "ssn");
        String result = processor.process("Contact phone and SSN are required");

        assertFalse(result.toLowerCase().contains("phone"));
        assertFalse(result.toLowerCase().contains("ssn"));
        assertTrue(result.contains("****"));
    }

    @Test
    void processAllAppliesToEveryItem() {
        TextNormalizationProcessor processor = new TextNormalizationProcessor();
        List<String> results = processor.processAll(List.of("  A  ", "  B  "));

        assertEquals(List.of("a", "b"), results);
    }
}
