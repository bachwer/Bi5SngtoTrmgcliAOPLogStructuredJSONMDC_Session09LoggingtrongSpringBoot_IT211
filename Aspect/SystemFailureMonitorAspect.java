package org.example.ex5_session9.Aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* org.example.ex5_session9.*(..))",
            throwing = "e"
    )
    public void monitorSystemFailure(Exception e) {

        try {

            String requestId = UUID.randomUUID().toString();

            MDC.put("requestId", requestId);

            log.error(
                    "SYSTEM_FAILURE - requestId={} - message={}",
                    requestId,
                    e.getMessage(),
                    e
            );

        } finally {

            MDC.clear();

        }

    }

}