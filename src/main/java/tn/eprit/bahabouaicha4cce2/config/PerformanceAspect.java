package tn.eprit.bahabouaicha4cce2.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.eprit.bahabouaicha4cce2.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = pjp.getSignature().getName();
            log.info("La méthode {} s'est exécutée en {} ms", methode, duree);
            if (duree > SEUIL_MS) {
                log.warn("ATTENTION: la méthode {} est lente ({} ms > {} ms)",
                        methode, duree, SEUIL_MS);
            }
        }
    }
}