package com.example;

import com.example.model.Employee;
import com.example.service.CalculatorService;

public class Main {
    public static void main(String[] args) {
        CalculatorService calculator = new CalculatorService();

        // Before + Around
        System.out.println("Result calculate: " + calculator.calculate(5, 3));

        // AfterThrowing
        try {
            calculator.divide(10, 0);
        } catch (Exception ignored) {}

        // Employee constructor + AfterReturning
        Employee emp = new Employee("Ivan");
        System.out.println(emp.getName());
    }
}
