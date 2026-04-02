import java.util.*;

class MultiLevelCache {
    Map<String, String> L1 = new HashMap<>();
    Map<String, String> L2 = new HashMap<>();

    public String get(String key) {
        if (L1.containsKey(key)) return "L1 HIT";

        if (L2.containsKey(key)) {
            L1.put(key, L2.get(key));
            return "L2 HIT";
        }

        L2.put(key, "DATA");
        return "DB HIT";
    }

    public static void main(String[] args) {
        MultiLevelCache m = new MultiLevelCache();

        System.out.println(m.get("video1"));
        System.out.println(m.get("video1"));
    }
}