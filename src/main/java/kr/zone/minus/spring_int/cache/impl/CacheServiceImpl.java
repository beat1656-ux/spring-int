package kr.zone.minus.spring_int.cache.impl;

import kr.zone.minus.spring_int.cache.CacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CacheServiceImpl implements CacheService {

    private final CacheManager cacheManager;

    @Override
    public Object get(String name, Object key) {
        return cacheManager.getCache(name).get(key).get();
    }

    @Override
    public void put(String name, Object key, Object value) {
        cacheManager.getCache(name).put(key, value);
    }

    @Override
    public void evict(String name, Object key) {
        cacheManager.getCache(name).evict(key);
    }

}
