package com.example.aspect;

public aspect OldStyleAspect {

pointcut calculateMethod() : execution(* com.example.service.CalculatorService.calculate(..));

before() : calculateMethod() {
    System.out.println("[Without annotations] before challenge calculate");
}
}
