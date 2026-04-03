package ttlcache;

public class Entry<V> {
    V value;
    long expireAt;

    public Entry(V value, long ttl){
        this.value = value;
        this.expireAt = System.currentTimeMillis() + ttl;
    }

    public boolean isExpired(){
        return System.currentTimeMillis() > expireAt;
    }
}