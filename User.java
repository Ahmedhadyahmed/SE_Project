public class User {
    private final String id;
    private final String email;

    public User(String id, String email) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid user ID");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");

        this.id = id;
        this.email = email;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "User[" + id + ", " + email + "]";
    }
}