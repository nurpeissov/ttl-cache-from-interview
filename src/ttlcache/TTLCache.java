package ttlcache;

import java.util.HashMap;

class TTLCache<K, V> {

    HashMap<K, Entry<V>> storage = new HashMap<>();

    void put(K key, V value, long ttlMillis) {
        Entry <V> entry = new Entry(value, ttlMillis);
        storage.put(key, entry);
    }

    V get(K key) {
        Entry<V> entry = storage.get(key);

        if(entry == null) {
            return null;
        }

        if(entry.isExpired()){
            storage.remove(key);
            return null;
        }

        return entry.value;
    }
}
