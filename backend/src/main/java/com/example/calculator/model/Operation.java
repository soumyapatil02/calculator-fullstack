package com.example.calculator.model;

/**
 * Enum representing supported calculator operations
 */
public enum Operation {
    ADD("Addition"),
    SUBTRACT("Subtraction"),
    MULTIPLY("Multiplication"),
    DIVIDE("Division"),
    MODULO("Modulo"),
    POWER("Power");

    private final String description;

    Operation(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}