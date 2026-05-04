package Storage;

public interface CacheStorage {

    void add(String key, String value);
    void remove(String key);
    boolean isFull();
    String get(String key);
}
