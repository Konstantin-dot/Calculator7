package com.example.service;

public class CalculatorService {

    public int calculate(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division into zero!");
        }
        return a / b;
    }
}
