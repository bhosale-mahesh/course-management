package com.mb.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect
public class ApiLoggingAspect {

    @Around("@within(ApiLogger) || @annotation(ApiLogger)")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        long startMillis = System.currentTimeMillis();
        String requestMethodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("Entry: {}:{}", requestMethodName, args);
        Object response = joinPoint.proceed();
        log.info("Exit: {}:{} in {}ms", requestMethodName, response, System.currentTimeMillis() - startMillis);
        return response;
    }

}
