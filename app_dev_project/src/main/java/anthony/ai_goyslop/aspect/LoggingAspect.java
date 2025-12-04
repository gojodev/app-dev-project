package anthony.ai_goyslop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.AfterThrowing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut 1: Log before all repository operations
    @Before("execution(* com.universe.repository.*.*(..)) && !execution(* com.universe.repository.*.findAll())")
    public void logBeforeRepositoryOperation(JoinPoint joinPoint) {
        logger.info("POINTCUT 1 - Repository Operation Started: {} with args: {}",
                joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    // Pointcut 2: Log after successful REST controller operations
    @AfterReturning(pointcut = "execution(* com.universe.controller.*.*(..)) && !execution(* com.universe.controller.*.get*())",
            returning = "result")
    public void logAfterControllerOperation(JoinPoint joinPoint, Object result) {
        logger.info("POINTCUT 2 - REST Operation Completed: {} returning: {}",
                joinPoint.getSignature().getName(), result != null ? result.getClass().getSimpleName() : "void");
    }

    // Pointcut 3: Log exceptions in service layer
    @AfterThrowing(pointcut = "execution(* com.universe.service.*.*(..))", throwing = "exception")
    public void logAfterException(JoinPoint joinPoint, Exception exception) {
        logger.error("POINTCUT 3 - Service Exception in: {} - Message: {}",
                joinPoint.getSignature().getName(), exception.getMessage());
    }
}
