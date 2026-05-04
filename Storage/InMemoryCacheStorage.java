package Storage;

import java.util.HashMap;
import java.util.Map;

public class InMemoryCacheStorage implements CacheStorage{
    private Map<String, String> storage;
    private int maxCapacity;

    public InMemoryCacheStorage(int maxCapacity) {
        storage = new HashMap<>();
        this.maxCapacity = maxCapacity;
    }

    @Override
    public void add(String key, String value) {
        storage.put(key, value);
    }

    @Override
    public void remove(String key) {
        storage.remove(key);
    }

    @Override
    public boolean isFull() {
        return storage.size() == maxCapacity;
    }

    @Override
    public String get(String key) {
        return storage.get(key);
    }
}
