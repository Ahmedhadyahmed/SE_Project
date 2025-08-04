import java.util.*;

public class UserManager {
    private static UserManager instance;
    private final Map<String, User> users = new HashMap<>();

    private UserManager() {}

    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public boolean addUser(String id, String email) {
        if (users.containsKey(id)) {
            System.out.println("User ID already exists");
            return false;
        }

        try {
            User newUser = new User(id, email);
            users.put(id, newUser);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public User searchUser(String query) {
        return users.values().stream()
                .filter(u -> u.getId().equals(query) || u.getEmail().equals(query))
                .findFirst()
                .orElse(null);
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered");
            return;
        }

        System.out.println("\nRegistered Users:");
        users.values().forEach(user ->
                System.out.println("ID: " + user.getId() + "\tEmail: " + user.getEmail()));
    }
}