package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * TP 01 (AOP) : journalisation automatique de la couche service.
 * Aucun service n'est modifié : c'est l'aspect qui ajoute les logs autour de leurs méthodes.
 */
@Slf4j      // Lombok crée le logger "log"
@Aspect     // cette classe contient du code transverse (un aspect)
@Component  // Spring doit en créer un bean, sinon l'aspect n'est jamais activé
public class LoggingAspect {

    // Pointcut : toutes les méthodes (*), de toutes les classes (*) du package service, quels que soient les paramètres (..)
    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void avantMethode(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();        // nom de la méthode appelée
        String parametres = Arrays.toString(joinPoint.getArgs());   // valeurs des paramètres reçus
        log.info("[AVANT] {} - paramètres : {}", methode, parametres);
    }

    // @After : s'exécute après la méthode, qu'elle réussisse ou lance une exception
    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void apresMethode(JoinPoint joinPoint) {
        log.info("[APRÈS] {} terminée", joinPoint.getSignature().getName());
    }
}
