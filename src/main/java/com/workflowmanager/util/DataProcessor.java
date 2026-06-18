package com.workflowmanager.util;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Generic, reusable contract for transforming a single input item of
 * type {@code T} into an output item of type {@code R}.
 * <p>
 * Demonstrates ABSTRACTION and reusable component design: any number
 * of concrete processors (trimming, normalizing, masking, etc.) can
 * implement this interface and be swapped in interchangeably wherever
 * a DataProcessor is expected (POLYMORPHISM).
 */
public interface DataProcessor<T, R> {

    R process(T input);

    /**
     * Default method providing reusable batch-processing behavior on
     * top of the single-item contract, so every implementation gets
     * this for free without duplicating loop logic.
     */
    default List<R> processAll(List<T> inputs) {
        return inputs.stream()
                .map(this::process)
                .collect(Collectors.toList());
    }
}
