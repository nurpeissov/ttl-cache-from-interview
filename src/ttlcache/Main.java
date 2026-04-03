package ttlcache;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        TTLCache<String, String> cache = new TTLCache<>();

        cache.put("a", "hello", 1000); // 1 second

        Thread.sleep(500);
        System.out.println(cache.get("a")); // "hello"

        Thread.sleep(600);
        System.out.println(cache.get("a")); // null
    }
}