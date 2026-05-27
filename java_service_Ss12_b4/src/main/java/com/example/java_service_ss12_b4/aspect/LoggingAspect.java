package com.example.java_service_ss12_b4.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.student.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {

        logger.info(
                "Entering method: {} with args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.student.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowing(Exception ex) {

        logger.warn(
                "Exception thrown in service: {}",
                ex.getMessage()
        );
    }

    @Around("execution(* com.example.student.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        logger.info(
                "Method {} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start)
        );

        return result;
    }
}