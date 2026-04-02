import java.util.*;

class UsernameChecker {
    private Map<String, Integer> usernameMap = new HashMap<>();
    private Map<String, Integer> attemptCount = new HashMap<>();

    public boolean checkAvailability(String username) {
        attemptCount.put(username, attemptCount.getOrDefault(username, 0) + 1);
        return !usernameMap.containsKey(username);
    }

    public void register(String username, int userId) {
        usernameMap.put(username, userId);
    }

    public List<String> suggestAlternatives(String username) {
        return Arrays.asList(username + "1", username + "2", username.replace("_", "."));
    }

    public String getMostAttempted() {
        return Collections.max(attemptCount.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public static void main(String[] args) {
        UsernameChecker uc = new UsernameChecker();
        uc.register("john_doe", 1);

        System.out.println(uc.checkAvailability("john_doe"));
        System.out.println(uc.checkAvailability("jane_smith"));
        System.out.println(uc.suggestAlternatives("john_doe"));
        System.out.println(uc.getMostAttempted());
    }
}