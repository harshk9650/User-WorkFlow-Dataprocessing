package com.workflowmanager.workflow.steps;

import com.workflowmanager.util.DataProcessor;
import com.workflowmanager.workflow.WorkflowContext;
import com.workflowmanager.workflow.WorkflowStep;

import java.util.List;

/**
 * Runs the registered {@link DataProcessor} over a list of raw records
 * found in the workflow context, storing the processed output back
 * into the context for downstream steps.
 */
public class DataProcessingStep extends WorkflowStep {

    private final DataProcessor<String, String> processor;

    public DataProcessingStep(DataProcessor<String, String> processor) {
        super("Data Processing");
        this.processor = processor;
    }

    @Override
    public boolean execute(WorkflowContext context) {
        List<String> rawRecords = context.get("rawRecords");
        if (rawRecords == null || rawRecords.isEmpty()) {
            System.out.println("No raw records found to process");
            return false;
        }

        List<String> processed = processor.processAll(rawRecords);
        context.put("processedRecords", processed);
        System.out.println("Processed " + processed.size() + " record(s)");
        return true;
    }
}
