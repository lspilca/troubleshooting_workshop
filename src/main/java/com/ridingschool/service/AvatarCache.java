package com.ridingschool.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Legacy placeholder kept to preserve repo history. Not a Spring bean anymore.
 * New implementation lives in package com.ridingschool.cache.AvatarCache
 */
public class AvatarCache {
    private final Map<Long, byte[]> cache = new ConcurrentHashMap<>();

    public void put(Long riderId, byte[] bytes) {
        cache.put(riderId, bytes);
    }

    public byte[] get(Long riderId) {
        return cache.get(riderId);
    }
}
