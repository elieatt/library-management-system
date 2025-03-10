package com.elie.attieh.library.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.logging.Logger;

@Aspect
@Component
public class LoggingAspect {
  private final Logger logger = Logger.getLogger(LoggingAspect.class.getName());

  @Pointcut("within(com.elie.attieh.library.controllers..*)")
  public void controllerMethods() {
  }

  @Pointcut("within(com.elie.attieh.library.services..*)")
  public void serviceMethods() {
  }

  @Before("controllerMethods() || serviceMethods()")
  public void logBefore(JoinPoint joinPoint) {
    logger.info("Executing: " + joinPoint.getSignature().toShortString() +
        " with arguments: " + Arrays.toString(joinPoint.getArgs()));
  }

  @AfterReturning(pointcut = "controllerMethods() || serviceMethods()", returning = "result")
  public void logAfter(JoinPoint joinPoint, Object result) {
    logger.info("Completed: " + joinPoint.getSignature().toShortString() +
        " with result: " + result);
  }

  @AfterThrowing(pointcut = "controllerMethods() || serviceMethods()", throwing = "ex")
  public void logException(JoinPoint joinPoint, Exception ex) {
    logger.severe("Exception in: " + joinPoint.getSignature().toShortString() +
        " - " + ex.getMessage());
  }
}
