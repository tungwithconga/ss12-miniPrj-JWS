package ra.ss12thuchanh.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Before("execution(* ra.ss12thuchanh.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Executing method: {} with args {}", joinPoint.getSignature(), joinPoint.getArgs());
    }

    @AfterReturning(pointcut = "execution(* ra.ss12thuchanh.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("Method {} returned {}", joinPoint.getSignature(), result);
    }

    @AfterThrowing(pointcut = "execution(* ra.ss12thuchanh.service.*.*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        log.error("Method {} threw exception {}", joinPoint.getSignature(), ex.getMessage());
    }
}
