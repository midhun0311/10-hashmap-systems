public class problem6 import java.util.*;

class RateLimiter {
    Map<String, Integer> map = new HashMap<>();

    public boolean allow(String client) {
        map.put(client, map.getOrDefault(client, 0) + 1);
        return map.get(client) <= 5;
    }

    public static void main(String[] args) {
        RateLimiter rl = new RateLimiter();

        for (int i = 0; i < 7; i++) {
            System.out.println(rl.allow("user1"));
        }
    }
}{
}
