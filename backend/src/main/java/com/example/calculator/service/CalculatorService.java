package com.example.calculator.service;

import com.example.calculator.model.Operation;
import com.example.calculator.model.CalculationResult;
import com.example.calculator.exception.InvalidOperationException;

import java.time.LocalDateTime;
import java.util.logging.Logger;

/**
 * Service class for calculator operations
 */
public class CalculatorService {
    private static final Logger LOGGER = Logger.getLogger(CalculatorService.class.getName());

    public CalculationResult calculate(double num1, double num2, Operation operation) 
            throws InvalidOperationException {
        double result;
        
        switch (operation) {
            case ADD:
                result = add(num1, num2);
                break;
            case SUBTRACT:
                result = subtract(num1, num2);
                break;
            case MULTIPLY:
                result = multiply(num1, num2);
                break;
            case DIVIDE:
                result = divide(num1, num2);
                break;
            case MODULO:
                result = modulo(num1, num2);
                break;
            case POWER:
                result = power(num1, num2);
                break;
            default:
                throw new InvalidOperationException("Unsupported operation: " + operation);
        }
        
        return new CalculationResult(num1, num2, operation, result, LocalDateTime.now());
    }

    private double add(double a, double b) {
        return a + b;
    }

    private double subtract(double a, double b) {
        return a - b;
    }

    private double multiply(double a, double b) {
        return a * b;
    }

    private double divide(double a, double b) throws InvalidOperationException {
        if (b == 0) {
            throw new InvalidOperationException("Cannot divide by zero");
        }
        return a / b;
    }

    private double modulo(double a, double b) throws InvalidOperationException {
        if (b == 0) {
            throw new InvalidOperationException("Cannot perform modulo with zero");
        }
        return a % b;
    }

    private double power(double a, double b) {
        return Math.pow(a, b);
    }
}