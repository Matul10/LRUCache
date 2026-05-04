package Strategy;

public interface EvictionStrategy {
    void keyAccessed(String key);
    String evict();
}
