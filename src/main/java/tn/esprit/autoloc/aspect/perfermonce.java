package tn.esprit.autoloc.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class perfermonce {
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object profile (ProceedingJoinPoint pjp) throws Throwable{

        long start =System.currentTimeMillis();
        Object obj =pjp.proceed();
        long elapseedTime = System.currentTimeMillis() - start;
        System.out.println("methode execution time : " + elapseedTime + " millisecond");
        return obj;
    }
}
