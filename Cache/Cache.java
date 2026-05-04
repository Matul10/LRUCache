package Cache;

import Storage.CacheStorage;
import Strategy.EvictionStrategy;

public class Cache {

    private CacheStorage storage;
    private EvictionStrategy strategy;

    public Cache(CacheStorage storage, EvictionStrategy strategy) {
        this.storage = storage;
        this.strategy = strategy;
    }

    public String get(String key){
        String value = storage.get(key);
        if(value != null) strategy.keyAccessed(key);
        return value!=null ? value : "key doesn't exist";
    }
    public void put(String key, String val){
        boolean isFull = storage.isFull();
        if(isFull){
            String removedKey = strategy.evict();
            storage.remove(removedKey);
        }
        storage.add(key,val);
        strategy.keyAccessed(key);
    }
}
