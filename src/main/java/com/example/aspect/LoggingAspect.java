package com.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class LoggingAspect {

    // Before
    @Before("execution(* com.example.service.CalculatorService.calculate(..))")
    public void logBeforeCalculate() {
        System.out.println("Calling the method calculate");
    }

    // AfterReturning
    @AfterReturning(pointcut = "execution(* com.example.model.Employee.getName(..))", returning = "result")
    public void logAfterReturning(String result) {
        System.out.println("Method getName returned: " + result);
    }

    // AfterThrowing
    @AfterThrowing(pointcut = "execution(* com.example.service.CalculatorService.divide(..))", throwing = "error")
    public void logAfterThrowing(Throwable error) {
        System.out.println("Exception: " + error.getMessage());
    }

    // Around
    @Around("execution(* com.example.service.CalculatorService.calculate(..))")
    public Object logAroundCalculate(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long time = System.currentTimeMillis() - start;
        System.out.println("Method calculate fulfent for " + time + " ms");
        return result;
    }
}
