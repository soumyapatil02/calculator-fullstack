package com.example.calculator.model;

import java.time.LocalDateTime;

/**
 * Model class representing a calculation result
 */
public class CalculationResult {
    private final double operand1;
    private final double operand2;
    private final Operation operation;
    private final double result;
    private final LocalDateTime timestamp;

    public CalculationResult(double operand1, double operand2, Operation operation, 
                           double result, LocalDateTime timestamp) {
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.operation = operation;
        this.result = result;
        this.timestamp = timestamp;
    }

    public double getOperand1() {
        return operand1;
    }

    public double getOperand2() {
        return operand2;
    }

    public Operation getOperation() {
        return operation;
    }

    public double getResult() {
        return result;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("%s: %.2f %s %.2f = %.2f at %s",
                operation.getDescription(), operand1, operation.name(), 
                operand2, result, timestamp);
    }
}