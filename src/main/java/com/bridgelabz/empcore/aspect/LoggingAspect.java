package com.bridgelabz.empcore.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* com.bridgelabz.empcore.service..*(..))")
    public Object logServiceMethods(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methodName = joinPoint.getSignature().getName();

        Object[] arguments = joinPoint.getArgs();

        long startTime = System.currentTimeMillis();

        logger.info("Method started: {}", methodName);
        logger.info("Arguments: {}", arguments);

        try {

            Object result = joinPoint.proceed();

            long executionTime =
                    System.currentTimeMillis() - startTime;

            logger.info(
                    "Method completed: {} | Execution time: {} ms",
                    methodName,
                    executionTime
            );

            return result;

        } catch (Exception exception) {

            long executionTime =
                    System.currentTimeMillis() - startTime;

            logger.error(
                    "Method failed: {} | Execution time: {} ms | Error: {}",
                    methodName,
                    executionTime,
                    exception.getMessage()
            );

            throw exception;
        }
    }
}