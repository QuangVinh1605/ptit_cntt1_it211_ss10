package org.example.ex_03.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around(
            "execution(* org.example.ex_03.service.InventoryService.*(..))"
    )
    public Object measure(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();
        String methodName =
                joinPoint
                        .getSignature()
                        .getName();

        try {

            return joinPoint.proceed();

        } catch (IllegalArgumentException ex) {

            long executionTime =
                    System.currentTimeMillis() - start;

            log.warn(
                    "Lỗi nghiệp vụ trong hàm {}: {} (thời gian: {} ms)",
                    methodName,
                    ex.getMessage(),
                    executionTime
            );

            throw ex;

        } catch (IllegalStateException ex) {

            long executionTime =
                    System.currentTimeMillis() - start;

            log.warn(
                    "Lỗi hệ thống trong hàm {}: {} (thời gian: {} ms)",
                    methodName,
                    ex.getMessage(),
                    executionTime
            );

            throw ex;

        } catch (DataAccessException ex) {

            long executionTime =
                    System.currentTimeMillis() - start;

            log.error(
                    "Lỗi truy cập Database trong hàm {}: {} (thời gian: {} ms)",
                    methodName,
                    ex.getMessage(),
                    executionTime
            );

            throw ex;

        } finally {

            long executionTime =
                    System.currentTimeMillis() - start;


            log.info(
                    "Hàm {} chạy mất {} ms",
                    methodName,
                    executionTime
            );

            if(executionTime > 500){

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        methodName,
                        executionTime
                );

            }

        }

    }

}