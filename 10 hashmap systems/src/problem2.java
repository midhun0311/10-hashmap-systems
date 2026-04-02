import java.util.*;
import java.util.concurrent.*;

class InventoryManager {
    private Map<String, Integer> stock = new ConcurrentHashMap<>();
    private Map<String, Queue<Integer>> waitingList = new ConcurrentHashMap<>();

    public void addProduct(String id, int count) {
        stock.put(id, count);
        waitingList.put(id, new ConcurrentLinkedQueue<>());
    }

    public synchronized String purchase(String id, int user) {
        if (stock.getOrDefault(id, 0) > 0) {
            stock.put(id, stock.get(id) - 1);
            return "Success";
        } else {
            waitingList.get(id).add(user);
            return "Waiting List";
        }
    }

    public static void main(String[] args) {
        InventoryManager im = new InventoryManager();
        im.addProduct("IPHONE", 2);

        System.out.println(im.purchase("IPHONE", 1));
        System.out.println(im.purchase("IPHONE", 2));
        System.out.println(im.purchase("IPHONE", 3));
    }
}