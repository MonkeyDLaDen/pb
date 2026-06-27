package org.dromara.common.cache.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Comparator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

@Deprecated
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class QueueUtils {

    private static final ConcurrentMap<String, Queue<Object>> QUEUES = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, DelayQueue<DelayedValue<Object>>> DELAYED_QUEUES = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, PriorityBlockingQueue<Object>> PRIORITY_QUEUES = new ConcurrentHashMap<>();

    public static CacheStoreUtils.LocalCacheClient getClient() {
        return CacheStoreUtils.getClient();
    }

    public static <T> boolean addQueueObject(String queueName, T data) {
        return queue(queueName).offer(data);
    }

    @SuppressWarnings("unchecked")
    public static <T> T getQueueObject(String queueName) {
        return (T) queue(queueName).poll();
    }

    public static <T> boolean removeQueueObject(String queueName, T data) {
        return queue(queueName).remove(data);
    }

    public static <T> boolean destroyQueue(String queueName) {
        return QUEUES.remove(queueName) != null;
    }

    public static <T> void addDelayedQueueObject(String queueName, T data, long time) {
        addDelayedQueueObject(queueName, data, time, TimeUnit.MILLISECONDS);
    }

    public static <T> void addDelayedQueueObject(String queueName, T data, long time, TimeUnit timeUnit) {
        delayedQueue(queueName).offer(new DelayedValue<>(data, timeUnit.toMillis(time)));
    }

    @SuppressWarnings("unchecked")
    public static <T> T getDelayedQueueObject(String queueName) {
        DelayedValue<Object> value = delayedQueue(queueName).poll();
        return value == null ? null : (T) value.value;
    }

    public static <T> boolean removeDelayedQueueObject(String queueName, T data) {
        return delayedQueue(queueName).removeIf(value -> Objects.equals(value.value, data));
    }

    public static <T> void destroyDelayedQueue(String queueName) {
        DELAYED_QUEUES.remove(queueName);
    }

    public static <T> boolean addPriorityQueueObject(String queueName, T data) {
        return priorityQueue(queueName).offer(data);
    }

    @SuppressWarnings("unchecked")
    public static <T> T getPriorityQueueObject(String queueName) {
        return (T) priorityQueue(queueName).poll();
    }

    public static <T> boolean removePriorityQueueObject(String queueName, T data) {
        return priorityQueue(queueName).remove(data);
    }

    public static <T> boolean destroyPriorityQueue(String queueName) {
        return PRIORITY_QUEUES.remove(queueName) != null;
    }

    public static <T> boolean trySetBoundedQueueCapacity(String queueName, int capacity) {
        queue(queueName);
        return true;
    }

    public static <T> boolean trySetBoundedQueueCapacity(String queueName, int capacity, boolean destroy) {
        if (destroy) {
            destroyBoundedQueue(queueName);
        }
        return trySetBoundedQueueCapacity(queueName, capacity);
    }

    public static <T> boolean addBoundedQueueObject(String queueName, T data) {
        return addQueueObject(queueName, data);
    }

    public static <T> T getBoundedQueueObject(String queueName) {
        return getQueueObject(queueName);
    }

    public static <T> boolean removeBoundedQueueObject(String queueName, T data) {
        return removeQueueObject(queueName, data);
    }

    public static <T> boolean destroyBoundedQueue(String queueName) {
        return destroyQueue(queueName);
    }

    public static <T> void subscribeBlockingQueue(String queueName, Function<T, CompletionStage<Void>> consumer, boolean isDelayed) {
        CompletableFuture.runAsync(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                T value = isDelayed ? getDelayedQueueObject(queueName) : getQueueObject(queueName);
                if (value != null) {
                    consumer.apply(value);
                }
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
    }

    private static Queue<Object> queue(String queueName) {
        return QUEUES.computeIfAbsent(queueName, key -> new ConcurrentLinkedQueue<>());
    }

    private static DelayQueue<DelayedValue<Object>> delayedQueue(String queueName) {
        return DELAYED_QUEUES.computeIfAbsent(queueName, key -> new DelayQueue<>());
    }

    private static PriorityBlockingQueue<Object> priorityQueue(String queueName) {
        return PRIORITY_QUEUES.computeIfAbsent(queueName, key -> new PriorityBlockingQueue<>(11, Comparator.comparing(Object::toString)));
    }

    private static final class DelayedValue<T> implements Delayed {
        private final T value;
        private final long runAt;

        private DelayedValue(T value, long delayMillis) {
            this.value = value;
            this.runAt = System.currentTimeMillis() + delayMillis;
        }

        @Override
        public long getDelay(TimeUnit unit) {
            return unit.convert(runAt - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override
        public int compareTo(Delayed other) {
            return Long.compare(getDelay(TimeUnit.MILLISECONDS), other.getDelay(TimeUnit.MILLISECONDS));
        }
    }
}
