package com.saborgourmet.restaurant.aspect;

import com.saborgourmet.restaurant.service.BitacoraService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class AuditoriaAspect {

    @Autowired
    private BitacoraService bitacoraService;

    // Pointcut para todos los controladores
    @Pointcut("within(com.saborgourmet.restaurant.controller..*)")
    public void controllerMethods() {}

    // Pointcut específico para métodos que modifican datos (crear, actualizar, eliminar)
    @Pointcut("execution(* com.saborgourmet.restaurant.service.*.save*(..)) || " +
            "execution(* com.saborgourmet.restaurant.service.*.delete*(..)) || " +
            "execution(* com.saborgourmet.restaurant.service.*.cambiar*(..))")
    public void modificacionMethods() {}

    // Auditoría para operaciones CRUD en servicios
    @AfterReturning(pointcut = "modificacionMethods()", returning = "result")
    public void auditarOperacionesCRUD(JoinPoint joinPoint, Object result) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String usuario = authentication != null ? authentication.getName() : "SISTEMA";

            String metodo = joinPoint.getSignature().getName();
            String clase = joinPoint.getTarget().getClass().getSimpleName();
            String modulo = obtenerModuloDesdeClase(clase);
            String accion = obtenerAccionDesdeMetodo(metodo);
            String descripcion = String.format("%s ejecutado en %s", accion, modulo);

            bitacoraService.registrarAccion(usuario, accion, modulo, descripcion);

        } catch (Exception e) {
            System.err.println("Error en auditoría AOP: " + e.getMessage());
        }
    }

    // Auditoría para accesos a controladores
    @AfterReturning("controllerMethods()")
    public void auditarAccesosController(JoinPoint joinPoint) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return;
            }

            String usuario = authentication.getName();
            String metodo = joinPoint.getSignature().getName();
            String clase = joinPoint.getTarget().getClass().getSimpleName();

            // Solo auditar métodos principales, no los de thymeleaf o internos
            if (metodo.startsWith("get") || metodo.startsWith("set") ||
                    metodo.contains("$") || metodo.contains("lambda")) {
                return;
            }

            String modulo = obtenerModuloDesdeClase(clase);
            String accion = "ACCESO";
            String descripcion = String.format("Acceso a %s.%s", clase, metodo);

            bitacoraService.registrarAccion(usuario, accion, modulo, descripcion);

        } catch (Exception e) {
            System.err.println("Error en auditoría de controladores: " + e.getMessage());
        }
    }

    private String obtenerModuloDesdeClase(String clase) {
        if (clase.contains("Cliente")) return "CLIENTES";
        if (clase.contains("Mesa")) return "MESAS";
        if (clase.contains("Pedido")) return "PEDIDOS";
        if (clase.contains("Plato")) return "PLATOS";
        if (clase.contains("Insumo")) return "INSUMOS";
        if (clase.contains("Auth")) return "AUTENTICACION";
        return "SISTEMA";
    }

    private String obtenerAccionDesdeMetodo(String metodo) {
        if (metodo.contains("save") || metodo.contains("guardar") || metodo.contains("crear"))
            return "CREAR";
        if (metodo.contains("update") || metodo.contains("actualizar") || metodo.contains("editar"))
            return "ACTUALIZAR";
        if (metodo.contains("delete") || metodo.contains("eliminar"))
            return "ELIMINAR";
        if (metodo.contains("cambiar"))
            return "CAMBIAR_ESTADO";
        return "EJECUTAR";
    }
}