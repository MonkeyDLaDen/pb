package org.dromara.demo.controller;

import cn.hutool.core.thread.ThreadUtil;
import com.baomidou.lock.annotation.Lock4j;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Local lock demo.
 */
@Slf4j
@RestController
@RequestMapping("/demo/cacheLock")
public class CacheLockController {

    private static final ConcurrentHashMap<String, ReentrantLock> LOCKS = new ConcurrentHashMap<>();

    @Lock4j(keys = {"#key"})
    @GetMapping("/testLock4j")
    public R<String> testLock4j(String key, String value) {
        System.out.println("start:" + key + ",time:" + LocalTime.now());
        ThreadUtil.sleep(10000);
        System.out.println("end :" + key + ",time:" + LocalTime.now());
        return R.ok("操作成功", value);
    }

    @GetMapping("/testLocalLock")
    public R<String> testLocalLock(String key, String value) throws InterruptedException {
        ReentrantLock lock = LOCKS.computeIfAbsent(key, item -> new ReentrantLock());
        if (!lock.tryLock(5, TimeUnit.SECONDS)) {
            throw new RuntimeException("业务处理中，请稍后再试");
        }
        try {
            ThreadUtil.sleep(8000);
            System.out.println("执行本地锁方法，当前线程:" + Thread.currentThread().getName());
        } finally {
            lock.unlock();
            if (!lock.hasQueuedThreads()) {
                LOCKS.remove(key, lock);
            }
        }
        return R.ok("操作成功", value);
    }

}