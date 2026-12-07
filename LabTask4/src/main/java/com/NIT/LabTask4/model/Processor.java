package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Processor dependency bean autowired by name into Laptop.
 */
public class Processor {

    private String processorId;
    private String processorName;
    private String generation;

    public String getProcessorId() {
        return processorId;
    }

    public void setProcessorId(String processorId) {
        this.processorId = BeanValidator.requireNonBlank(processorId, "processorId");
    }

    public String getProcessorName() {
        return processorName;
    }

    public void setProcessorName(String processorName) {
        this.processorName = BeanValidator.requireNonBlank(processorName, "processorName");
    }

    public String getGeneration() {
        return generation;
    }

    public void setGeneration(String generation) {
        this.generation = BeanValidator.requireNonBlank(generation, "generation");
    }

    @Override
    public String toString() {
        return "Processor [processorId=" + processorId + ", processorName=" + processorName + ", generation=" + generation + "]";
    }
}
