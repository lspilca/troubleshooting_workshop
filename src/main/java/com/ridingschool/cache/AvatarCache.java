package com.ridingschool.cache;

import com.ridingschool.dto.AvatarInfo;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@ConditionalOnProperty(prefix = "exercises.ex3", name = "enabled", havingValue = "true", matchIfMissing = false)
public class AvatarCache {
  private final Map<Long, byte[]> cache = new ConcurrentHashMap<>();
  private final Map<Long, Instant> timestamps = new ConcurrentHashMap<>();

  public void put(Long riderId, byte[] bytes) {
    cache.put(riderId, bytes);
    timestamps.put(riderId, Instant.now());
  }
  public byte[] get(Long riderId) { return cache.get(riderId); }
  public AvatarInfo info(Long riderId) {
    var b = cache.get(riderId);
    return (b == null) ? null : new AvatarInfo(riderId, b.length, timestamps.get(riderId));
  }
  public int size() { return cache.size(); }

}
