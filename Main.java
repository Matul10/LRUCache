import Cache.Cache;
import Storage.CacheStorage;
import Storage.InMemoryCacheStorage;
import Strategy.EvictionStrategy;
import Strategy.LRUEvictionStrategy;

public class Main {
    public static void main(String[] args) {
        CacheStorage storage = new InMemoryCacheStorage(2);
        EvictionStrategy strategy = new LRUEvictionStrategy();
        Cache lruCache = new Cache(storage,strategy);

        lruCache.put("1","2");
        lruCache.put("4","3");
        System.out.println(lruCache.get("1"));
        lruCache.put("5","9");
        System.out.println(lruCache.get("4"));
        System.out.println(lruCache.get("1"));
        System.out.println(lruCache.get("5"));
    }
}
