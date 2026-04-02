import java.util.*;

class DNSCache {
    class Entry {
        String ip;
        long expiry;

        Entry(String ip, long ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + ttl;
        }
    }

    private Map<String, Entry> cache = new HashMap<>();

    public String resolve(String domain) {
        if (cache.containsKey(domain)) {
            Entry e = cache.get(domain);
            if (System.currentTimeMillis() < e.expiry) {
                return "Cache HIT: " + e.ip;
            }
        }
        String ip = "1.1.1.1";
        cache.put(domain, new Entry(ip, 2000));
        return "Cache MISS: " + ip;
    }

    public static void main(String[] args) throws Exception {
        DNSCache dns = new DNSCache();

        System.out.println(dns.resolve("google.com"));
        Thread.sleep(1000);
        System.out.println(dns.resolve("google.com"));
        Thread.sleep(2000);
        System.out.println(dns.resolve("google.com"));
    }
}
