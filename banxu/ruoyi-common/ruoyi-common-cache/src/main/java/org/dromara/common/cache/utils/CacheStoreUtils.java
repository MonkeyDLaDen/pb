package org.dromara.common.cache.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.dromara.common.cache.enums.RateType;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings({"unchecked", "rawtypes"})
public class CacheStoreUtils {

    private static final ConcurrentMap<String, Entry> STORE = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, AtomicLong> ATOMIC_STORE = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, WindowCounter> RATE_LIMITERS = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, CopyOnWriteArrayList<Consumer<Object>>> TOPICS = new ConcurrentHashMap<>();
    private static final LocalCacheClient CLIENT = new LocalCacheClient();

    public static long rateLimiter(String key, RateType rateType, int rate, int rateInterval) {
        return rateLimiter(key, rateType, rate, rateInterval, 0);
    }

    public static long rateLimiter(String key, RateType rateType, int rate, int rateInterval, int timeout) {
        long now = System.currentTimeMillis();
        WindowCounter counter = RATE_LIMITERS.computeIfAbsent(key, k -> new WindowCounter(now));
        synchronized (counter) {
            long intervalMillis = Duration.ofSeconds(rateInterval).toMillis();
            if (now - counter.windowStart >= intervalMillis) {
                counter.windowStart = now;
                counter.count = 0;
            }
            if (counter.count >= rate) {
                return -1L;
            }
            counter.count++;
            return Math.max(rate - counter.count, 0);
        }
    }

    public static LocalCacheClient getClient() {
        return CLIENT;
    }

    public static <T> void publish(String channelKey, T msg, Consumer<T> consumer) {
        publish(channelKey, msg);
        consumer.accept(msg);
    }

    public static <T> void publish(String channelKey, T msg) {
        TOPICS.getOrDefault(channelKey, new CopyOnWriteArrayList<>())
            .forEach(consumer -> consumer.accept(msg));
    }

    public static <T> void subscribe(String channelKey, Class<T> clazz, Consumer<T> consumer) {
        TOPICS.computeIfAbsent(channelKey, key -> new CopyOnWriteArrayList<>())
            .add(message -> consumer.accept(clazz.cast(message)));
    }

    public static <T> void setCacheObject(final String key, final T value) {
        setCacheObject(key, value, false);
    }

    public static <T> void setCacheObject(final String key, final T value, final boolean isSaveTtl) {
        Entry old = STORE.get(key);
        long expireAt = isSaveTtl && old != null ? old.expireAt : 0L;
        STORE.put(key, new Entry(value, expireAt));
    }

    public static <T> void setCacheObject(final String key, final T value, final Duration duration) {
        STORE.put(key, new Entry(value, expiresAt(duration)));
    }

    public static <T> boolean setObjectIfAbsent(final String key, final T value, final Duration duration) {
        cleanup(key);
        Entry entry = new Entry(value, expiresAt(duration));
        return STORE.putIfAbsent(key, entry) == null;
    }

    public static <T> boolean setObjectIfExists(final String key, final T value, final Duration duration) {
        cleanup(key);
        if (!STORE.containsKey(key)) {
            return false;
        }
        STORE.put(key, new Entry(value, expiresAt(duration)));
        return true;
    }

    public static boolean expire(final String key, final long timeout) {
        return expire(key, Duration.ofSeconds(timeout));
    }

    public static boolean expire(final String key, final Duration duration) {
        cleanup(key);
        return STORE.computeIfPresent(key, (k, entry) -> new Entry(entry.value, expiresAt(duration))) != null;
    }

    public static <T> T getCacheObject(final String key) {
        Entry entry = getEntry(key);
        return entry == null ? null : (T) entry.value;
    }

    public static <T> long getTimeToLive(final String key) {
        Entry entry = getEntry(key);
        if (entry == null) {
            return -2L;
        }
        if (entry.expireAt == 0L) {
            return -1L;
        }
        return Math.max(entry.expireAt - System.currentTimeMillis(), 0L);
    }

    public static boolean deleteObject(final String key) {
        return STORE.remove(key) != null;
    }

    public static void deleteObject(final Collection collection) {
        collection.forEach(item -> STORE.remove(String.valueOf(item)));
    }

    public static boolean isExistsObject(final String key) {
        return getEntry(key) != null;
    }

    public static <T> boolean setCacheList(final String key, final List<T> dataList) {
        STORE.put(key, new Entry(new ArrayList<>(dataList), 0L));
        return true;
    }

    public static <T> boolean addCacheList(final String key, final T data) {
        List<T> list = getCacheObject(key);
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(data);
        STORE.put(key, new Entry(list, ttlOrNoExpire(key)));
        return true;
    }

    public static <T> List<T> getCacheList(final String key) {
        List<T> list = getCacheObject(key);
        return list == null ? Collections.emptyList() : new ArrayList<>(list);
    }

    public static <T> List<T> getCacheListRange(final String key, int form, int to) {
        List<T> list = getCacheList(key);
        if (list.isEmpty()) {
            return list;
        }
        int fromIndex = Math.max(form, 0);
        int toIndex = Math.min(to + 1, list.size());
        if (fromIndex >= toIndex) {
            return Collections.emptyList();
        }
        return new ArrayList<>(list.subList(fromIndex, toIndex));
    }

    public static <T> boolean setCacheSet(final String key, final Set<T> dataSet) {
        STORE.put(key, new Entry(new HashSet<>(dataSet), 0L));
        return true;
    }

    public static <T> boolean addCacheSet(final String key, final T data) {
        Set<T> set = getCacheObject(key);
        if (set == null) {
            set = new HashSet<>();
        }
        set.add(data);
        STORE.put(key, new Entry(set, ttlOrNoExpire(key)));
        return true;
    }

    public static <T> Set<T> getCacheSet(final String key) {
        Set<T> set = getCacheObject(key);
        return set == null ? Collections.emptySet() : new HashSet<>(set);
    }

    public static <T> void setCacheMap(final String key, final Map<String, T> dataMap) {
        if (dataMap != null) {
            STORE.put(key, new Entry(new HashMap<>(dataMap), 0L));
        }
    }

    public static <T> Map<String, T> getCacheMap(final String key) {
        Map<String, T> map = getCacheObject(key);
        return map == null ? Collections.emptyMap() : new HashMap<>(map);
    }

    public static <T> Set<String> getCacheMapKeySet(final String key) {
        return getCacheMap(key).keySet();
    }

    public static <T> void setCacheMapValue(final String key, final String hKey, final T value) {
        Map<String, T> map = getCacheObject(key);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(hKey, value);
        STORE.put(key, new Entry(map, ttlOrNoExpire(key)));
    }

    public static <T> T getCacheMapValue(final String key, final String hKey) {
        Map<String, T> map = getCacheObject(key);
        return map == null ? null : map.get(hKey);
    }

    public static <T> T delCacheMapValue(final String key, final String hKey) {
        Map<String, T> map = getCacheObject(key);
        return map == null ? null : map.remove(hKey);
    }

    public static <T> void delMultiCacheMapValue(final String key, final Set<String> hKeys) {
        Map<String, T> map = getCacheObject(key);
        if (map != null) {
            hKeys.forEach(map::remove);
        }
    }

    public static <K, V> Map<K, V> getMultiCacheMapValue(final String key, final Set<K> hKeys) {
        Map<K, V> map = getCacheObject(key);
        if (map == null) {
            return Collections.emptyMap();
        }
        return map.entrySet().stream()
            .filter(entry -> hKeys.contains(entry.getKey()))
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static void setAtomicValue(String key, long value) {
        ATOMIC_STORE.computeIfAbsent(key, k -> new AtomicLong()).set(value);
    }

    public static long getAtomicValue(String key) {
        return ATOMIC_STORE.computeIfAbsent(key, k -> new AtomicLong()).get();
    }

    public static long incrAtomicValue(String key) {
        return ATOMIC_STORE.computeIfAbsent(key, k -> new AtomicLong()).incrementAndGet();
    }

    public static long decrAtomicValue(String key) {
        return ATOMIC_STORE.computeIfAbsent(key, k -> new AtomicLong()).decrementAndGet();
    }

    public static Collection<String> keys(final String pattern) {
        cleanupAll();
        Pattern regex = Pattern.compile(globToRegex(pattern));
        return STORE.keySet().stream().filter(key -> regex.matcher(key).matches()).collect(Collectors.toList());
    }

    public static void deleteKeys(final String pattern) {
        keys(pattern).forEach(STORE::remove);
    }

    public static Boolean hasKey(String key) {
        return getEntry(key) != null;
    }

    private static Entry getEntry(String key) {
        cleanup(key);
        return STORE.get(key);
    }

    private static void cleanup(String key) {
        Entry entry = STORE.get(key);
        if (entry != null && entry.isExpired()) {
            STORE.remove(key, entry);
        }
    }

    private static void cleanupAll() {
        STORE.keySet().forEach(CacheStoreUtils::cleanup);
    }

    private static long expiresAt(Duration duration) {
        return duration == null || duration.isZero() || duration.isNegative() ? 0L : System.currentTimeMillis() + duration.toMillis();
    }

    private static long ttlOrNoExpire(String key) {
        Entry entry = STORE.get(key);
        return entry == null ? 0L : entry.expireAt;
    }

    private static String globToRegex(String pattern) {
        StringBuilder builder = new StringBuilder();
        for (char c : pattern.toCharArray()) {
            if (c == '*') {
                builder.append(".*");
            } else if ("\\.[]{}()+-^$?|".indexOf(c) >= 0) {
                builder.append('\\').append(c);
            } else {
                builder.append(c);
            }
        }
        return builder.toString();
    }

    private record Entry(Object value, long expireAt) {
        boolean isExpired() {
            return expireAt > 0 && System.currentTimeMillis() >= expireAt;
        }
    }

    private static final class WindowCounter {
        private long windowStart;
        private int count;

        private WindowCounter(long windowStart) {
            this.windowStart = windowStart;
        }
    }

    public static final class LocalCacheClient {
        private final String id = UUID.randomUUID().toString();

        public String getId() {
            return id;
        }
    }
}
