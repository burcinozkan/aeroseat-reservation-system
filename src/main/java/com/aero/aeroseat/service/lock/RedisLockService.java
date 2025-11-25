package com.aero.aeroseat.service.lock;

import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisLockService {

    private final RedissonClient redissonClient;

    public RLock acquireLock(String key) {
        RLock lock = redissonClient.getLock(key);
        try {
            boolean isLocked = lock.tryLock(
                    5,    
                    10,   // lock timeout
                    TimeUnit.SECONDS
            );
            if (!isLocked) {
                throw new IllegalStateException("Resource currently locked: " + key);
            }
            return lock;
        } catch (InterruptedException e) {
            throw new IllegalStateException("Could not obtain Redis lock: " + key);
        }
    }

    public void releaseLock(RLock lock) {
        if (lock != null && lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }
}
