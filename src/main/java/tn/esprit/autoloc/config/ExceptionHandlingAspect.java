package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * TP 03 (AOP) : trace centralisée des exceptions lancées par la couche service.
 * L'aspect ne "mange" pas l'exception : elle continue jusqu'au GlobalExceptionHandler.
 */
@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    // throwing = "ex" : le nom doit être identique au paramètre "ex" de la méthode
    @AfterThrowing(pointcut = "execution(* tn.esprit.autoloc.service.*.*(..))", throwing = "ex")
    public void apresException(JoinPoint joinPoint, Exception ex) {
        log.error("[ERREUR] dans {} : {} ({})",
                joinPoint.getSignature().getName(),   // méthode concernée
                ex.getMessage(),                      // message de l'exception
                ex.getClass().getSimpleName());       // type de l'exception
    }
}
