package com.example.app_dev_project.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut 1: Log all controller method calls
    @Pointcut("execution(* com.example.app_dev_project.controller..*(..))")
    public void controllerMethods() {}

    @Before("controllerMethods()")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        logger.info("Controller method called: {} with arguments: {}", methodName, Arrays.toString(args));
    }

    // Pointcut 2: Log service method execution time
    @Pointcut("execution(* com.example.app_dev_project.services..*(..))")
    public void serviceMethods() {}

    @Around("serviceMethods()")
    public Object logServiceExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        long startTime = System.currentTimeMillis();

        logger.info("Service method starting: {}", methodName);

        Object result;
        try {
            result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;
            logger.info("Service method completed: {} in {} ms", methodName, executionTime);
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.error("Service method failed: {} after {} ms with exception: {}",
                        methodName, executionTime, e.getMessage());
            throw e;
        }

        return result;
    }

    // Pointcut 3: Log repository operations
    @Pointcut("execution(* com.example.app_dev_project.repositories..*(..))")
    public void repositoryMethods() {}

    @AfterReturning(pointcut = "repositoryMethods()", returning = "result")
    public void logAfterRepository(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();
        logger.info("Repository method executed: {} returned: {}",
                   methodName,
                   result != null ? result.getClass().getSimpleName() : "null");
    }
}

