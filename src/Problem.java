import java.util.*;

public class Problem {

    // Stores registered usernames
    private HashMap<String, Integer> usernameMap;

    // Stores attempt frequency
    private HashMap<String, Integer> attemptFrequency;

    public Problem() {
        usernameMap = new HashMap<>();
        attemptFrequency = new HashMap<>();
    }

    // Register new user
    public void registerUser(String username, int userId) {
        usernameMap.put(username, userId);
    }

    // Check availability
    public boolean checkAvailability(String username) {

        // Track attempt frequency
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        // Check username existence
        return !usernameMap.containsKey(username);
    }

    // Suggest alternative usernames
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String newName = username + i;

            if (!usernameMap.containsKey(newName)) {
                suggestions.add(newName);
            }
        }

        // Modify with dot
        String dotName = username.replace("_", ".");
        if (!usernameMap.containsKey(dotName)) {
            suggestions.add(dotName);
        }

        return suggestions;
    }

    // Find most attempted username
    public String getMostAttempted() {

        String mostAttempted = "";
        int max = 0;

        for (String name : attemptFrequency.keySet()) {

            if (attemptFrequency.get(name) > max) {
                max = attemptFrequency.get(name);
                mostAttempted = name;
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        Problem system = new Problem();

        system.registerUser("john_doe", 101);
        system.registerUser("admin", 1);

        System.out.println(system.checkAvailability("john_doe"));
        System.out.println(system.checkAvailability("jane_smith"));

        System.out.println(system.suggestAlternatives("john_doe"));

        System.out.println(system.getMostAttempted());
    }
}