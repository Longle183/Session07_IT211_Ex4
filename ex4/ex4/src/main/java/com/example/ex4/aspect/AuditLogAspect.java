package com.example.ex4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.ex4.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().toShortString();

        String logContent = LocalDateTime.now()
                + " | Method: " + methodName
                + " | Error: " + ex.getClass().getSimpleName()
                + " | Message: " + ex.getMessage()
                + System.lineSeparator();

        try (FileWriter writer = new FileWriter("audit-error.log", true)) {
            writer.write(logContent);
        } catch (IOException e) {
            System.out.println("Không thể ghi file log: " + e.getMessage());
        }
    }
}