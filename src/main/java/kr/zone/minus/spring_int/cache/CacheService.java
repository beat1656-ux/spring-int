package kr.zone.minus.spring_int.cache;

public interface CacheService {

    Object get(String name, Object key);

    void put(String name, Object key, Object value);

    void evict(String name, Object key);
}
