package org.dromara.common.core.lock;

import com.baomidou.lock.annotation.Lock4j;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.context.expression.MethodBasedEvaluationContext;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * JVM-local lock aspect used by the cache-only runtime.
 */
@Slf4j
@Aspect
@Component
public class LocalLockAspect {

    private static final ConcurrentHashMap<String, ReentrantLock> LOCKS = new ConcurrentHashMap<>();
    private static final ExpressionParser PARSER = new SpelExpressionParser();
    private static final DefaultParameterNameDiscoverer PARAMETER_NAME_DISCOVERER = new DefaultParameterNameDiscoverer();

    @Around("@annotation(lock4j)")
    public Object around(ProceedingJoinPoint point, Lock4j lock4j) throws Throwable {
        String lockKey = buildLockKey(point, lock4j);
        ReentrantLock lock = LOCKS.computeIfAbsent(lockKey, key -> new ReentrantLock());
        boolean acquired = lock.tryLock(Math.max(lock4j.acquireTimeout(), 0L), TimeUnit.MILLISECONDS);
        if (!acquired) {
            throw new IllegalStateException("业务处理中，请稍后再试");
        }
        try {
            return point.proceed();
        } finally {
            lock.unlock();
            if (!lock.hasQueuedThreads()) {
                LOCKS.remove(lockKey, lock);
            }
        }
    }

    private String buildLockKey(ProceedingJoinPoint point, Lock4j lock4j) {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        String methodKey = method.getDeclaringClass().getName() + "." + method.getName();
        if (lock4j.keys().length == 0) {
            return methodKey + Arrays.deepToString(point.getArgs());
        }
        MethodBasedEvaluationContext context = new MethodBasedEvaluationContext(
            point.getTarget(), method, point.getArgs(), PARAMETER_NAME_DISCOVERER);
        String key = Arrays.stream(lock4j.keys())
            .map(expression -> parseExpression(expression, context))
            .filter(Objects::nonNull)
            .map(String::valueOf)
            .collect(Collectors.joining(":"));
        return methodKey + ":" + key;
    }

    private Object parseExpression(String expression, MethodBasedEvaluationContext context) {
        try {
            return PARSER.parseExpression(expression).getValue(context);
        } catch (Exception ex) {
            log.debug("Local lock key expression parse failed: {}", expression, ex);
            return expression;
        }
    }

}
