package DSA2.Stack;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRU {
    private final int capacity;
    private final LinkedHashMap<Integer, Integer> cache;

    public LRU(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }

        this.capacity = capacity;
        this.cache = new LinkedHashMap<>(16, 0.75f, true);
    }

    public int get(int key) {
        Integer value = cache.get(key); // A successful get marks the key recently used.
        return value == null ? -1 : value;
    }

    public void set(int key, int value) {
        if (capacity == 0) {
            return;
        }

        cache.put(key, value); // Inserts or updates, and marks the key recently used.

        if (cache.size() > capacity) {
            Map.Entry<Integer, Integer> leastRecentlyUsed =
                    cache.entrySet().iterator().next();
            cache.remove(leastRecentlyUsed.getKey());
        }
    }

    public static void main(String[] args) {
        LRU cache = new LRU(2);
        cache.set(2, 10);
        cache.set(3, 15);

        System.out.println(cache.get(3)); // -1
        System.out.println(cache.get(2)); // 10
        System.out.println(cache.get(2)); // 10
    }
}