import java.util.*;

class Analytics {
    Map<String, Integer> views = new HashMap<>();

    public void process(String url) {
        views.put(url, views.getOrDefault(url, 0) + 1);
    }

    public void top() {
        views.entrySet().stream()
                .sorted((a,b)->b.getValue()-a.getValue())
                .limit(3)
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        Analytics a = new Analytics();

        a.process("/home");
        a.process("/home");
        a.process("/news");

        a.top();
    }
}