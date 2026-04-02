import java.util.*;

class Autocomplete {
    Map<String, Integer> map = new HashMap<>();

    public void add(String q) {
        map.put(q, map.getOrDefault(q, 0) + 1);
    }

    public void search(String prefix) {
        map.keySet().stream()
                .filter(k -> k.startsWith(prefix))
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        Autocomplete ac = new Autocomplete();

        ac.add("java");
        ac.add("javascript");

        ac.search("jav");
    }
}