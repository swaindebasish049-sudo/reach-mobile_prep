package reachMobile.preparation.collectionsPrep;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class CustomCacheUsingHashMap<K, V> {
    private final int capacity;
    private final Map<K, V> cache;
    private final LinkedList<K> order;

    public CustomCacheUsingHashMap(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.order = new LinkedList<>();
    }

    public V get(K key) {
        if (!cache.containsKey(key)) return null;
        order.remove(key);
        order.addFirst(key);
        return cache.get(key);
    }

    public void put(K key, V value) {
        if (cache.containsKey(key)) {
            order.remove(key);
        } else if (cache.size() == capacity) {
            K leastUsed = order.removeLast();
            cache.remove(leastUsed);
        }
        order.addFirst(key);
        cache.put(key, value);
    }

    public static void main(String[] args) {
        CustomCacheUsingHashMap<Integer, String> cache = new CustomCacheUsingHashMap<>(3);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        cache.get(1);
        cache.put(4, "D");
        System.out.println(cache.cache);
    }
}

