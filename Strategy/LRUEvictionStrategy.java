package Strategy;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class LRUEvictionStrategy implements EvictionStrategy{
    private Deque<String> accessOrderList;
    private Set<String> elements;

    public LRUEvictionStrategy() {
        accessOrderList = new LinkedList<>();
        elements = new HashSet<>();
    }

    @Override
    public void keyAccessed(String key) {
        if(accessOrderList.contains(key)){
            accessOrderList.remove(key);
        }
        accessOrderList.addLast(key);
    }

    @Override
    public String evict() {
        String evicted = accessOrderList.removeFirst();
        return evicted;
    }

}
