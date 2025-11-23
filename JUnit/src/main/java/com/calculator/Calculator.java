package com.calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private double result;
    private List<String> history;

    public Calculator() {
        this.result = 0.0;
        this.history = new ArrayList<>();
    }

    public double sum(double a, double b) {
        result = a + b;
        appendToHistory("sum", a, b, result);
        return result;
    }

    public double subtract(double a, double b) {
        result = a - b;
        appendToHistory("subtract", a, b, result);
        return result;
    }

    public double multiply(double a, double b) {
        result = a * b;
        appendToHistory("multiply", a, b, result);
        return result;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        result = a / b;
        appendToHistory("divide", a, b, result);
        return result;
    }

    public double getResult() {
        return result;
    }

    private void appendToHistory(String operation, double a, double b, double result) {
        String entry = String.format("%s(%.2f, %.2f) = %.2f", operation, a, b, result);
        history.add(entry);
    }

    public String displayHistory() {
        if (history.isEmpty()) {
            return "No history available";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < history.size(); i++) {
            sb.append(i + 1).append(". ").append(history.get(i)).append("\n");
        }
        return sb.toString().trim();
    }

    public void clearHistory() {
        history.clear();
    }
}
