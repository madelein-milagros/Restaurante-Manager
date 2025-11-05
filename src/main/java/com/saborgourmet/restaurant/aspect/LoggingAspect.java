package com.saborgourmet.restaurant.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // Pointcut para servicios
    @Pointcut("within(com.saborgourmet.restaurant.service..*)")
    public void serviceMethods() {}

    // Pointcut para controladores
    @Pointcut("within(com.saborgourmet.restaurant.controller..*)")
    public void controllerMethods() {}

    // Log antes de ejecutar métodos de servicio
    @Before("serviceMethods()")
    public void logBeforeService(JoinPoint joinPoint) {
        logger.info("🔧 Ejecutando servicio: {}.{}() con argumentos: {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                joinPoint.getArgs());
    }

    // Log después de ejecutar métodos de servicio
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterService(JoinPoint joinPoint, Object result) {
        logger.info("✅ Servicio completado: {}.{}() retornó: {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                result);
    }

    // Log de errores en servicios
    @AfterThrowing(pointcut = "serviceMethods()", throwing = "error")
    public void logAfterThrowingService(JoinPoint joinPoint, Throwable error) {
        logger.error("❌ Error en servicio: {}.{}() - Causa: {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                error.getMessage());
    }

    // Log de accesos a controladores
    @Before("controllerMethods()")
    public void logControllerAccess(JoinPoint joinPoint) {
        logger.info("🌐 Acceso a controlador: {}.{}()",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName());
    }
}