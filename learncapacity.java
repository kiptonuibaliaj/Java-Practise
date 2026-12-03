public class StringCache {
    private final int capacity = 100;
    private final Map<String, CacheEntry> cache = new HashMap<>();
    
    public String get(String key) {
        // Get the entry for the specified key
        CacheEntry entry = cache.get(key);
        if (entry == null) return null;
        // Update its access time
        entry.updateAccessTime();
        return entry.value;
    }
    
    public void put(String key, String value) {
        cache.put(key, new CacheEntry(value));
        if (cache.size() > capacity) {
            // If capacity exceeded, remove least recently used
            removeLeastRecentlyUsed();
        }
    }