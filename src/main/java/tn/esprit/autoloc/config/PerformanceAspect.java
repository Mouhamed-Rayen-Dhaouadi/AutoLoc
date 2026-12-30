package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * TP 02 (AOP) : mesure du temps d'exécution des méthodes de la couche service.
 */
@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000; // au-delà de 1000 ms, la méthode est signalée comme lente

    // @Around entoure la méthode : on agit avant ET après, et on décide quand elle s'exécute
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();       // heure de départ

        Object resultat = joinPoint.proceed();         // exécute la vraie méthode (sans ça, elle ne s'exécute jamais)

        long duree = System.currentTimeMillis() - debut;
        String methode = joinPoint.getSignature().toShortString();
        if (duree > SEUIL_MS) {
            log.warn("[LENT] {} a pris {} ms", methode, duree);
        } else {
            log.info("[PERF] {} a pris {} ms", methode, duree);
        }
        return resultat;                               // on rend le résultat, sinon l'appelant reçoit null
    }
}
