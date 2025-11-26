package com.example.app_dev_project.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect for logging cross-cutting concerns in the application.
 * Demonstrates 3 types of logging pointcuts:
 * 1. Controller method execution logging (Before/After)
 * 2. Service method performance monitoring (Around)
 * 3. Exception logging (AfterThrowing)
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    /**
     * Pointcut 1: Log all controller method calls
     * This logs before and after any controller method execution
     */
    @Before("execution(* com.example.app_dev_project.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();

        log.info("==> Entering Controller Method: {} with arguments: {}",
                methodName, Arrays.toString(args));
    }

    @AfterReturning(pointcut = "execution(* com.example.app_dev_project.controller..*(..))",
                    returning = "result")
    public void logAfterControllerMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();

        log.info("<== Exiting Controller Method: {} with result: {}",
                methodName, result);
    }

    /**
     * Pointcut 2: Monitor performance of all service layer methods
     * This wraps service methods to measure execution time
     */
    @Around("execution(* com.example.app_dev_project.services..*Impl.*(..))")
    public Object logServiceMethodPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        long startTime = System.currentTimeMillis();

        log.debug(">>> Service Method Started: {}", methodName);

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            log.info("<<< Service Method Completed: {} | Execution Time: {} ms",
                    methodName, executionTime);

            return result;
        } catch (Throwable ex) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("!!! Service Method Failed: {} | Execution Time: {} ms | Error: {}",
                    methodName, executionTime, ex.getMessage());
            throw ex;
        }
    }

    /**
     * Pointcut 3: Log all exceptions thrown in the application
     * This catches and logs exceptions from any method in the app
     */
    @AfterThrowing(pointcut = "execution(* com.example.app_dev_project..*(..))",
                   throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        log.error("*** Exception in {}.{}: {} - Message: {}",
                className,
                methodName,
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}

