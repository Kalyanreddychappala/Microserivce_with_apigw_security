package in.co.practice.ms.user.registration.logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GlobalLogger {
	
	private static final Logger LOGGER=LoggerFactory.getLogger(GlobalLogger.class);
	
	@Pointcut("execution (* in.co.practice.ms.user.registration ..*(..))")
	public void pointcut() {
		
	}
	@Around("pointcut()")
	public Object aroundAll(ProceedingJoinPoint joinPoint) throws Throwable {
		LOGGER.info("start->>"+joinPoint.getSignature());
		Object obj=joinPoint.proceed();
		LOGGER.info("end->>"+joinPoint.getSignature());
		return obj;
	}
}
