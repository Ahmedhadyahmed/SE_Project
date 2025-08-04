import java.util.*;

public class AudienceSegment {
    private final String id;
    private final String name;
    private String description;
    private final List<SegmentObserver> observers = new ArrayList<>();
    private final List<String> assignedUsers = new ArrayList<>(); // NEW

    public AudienceSegment(String id, String name, String description) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid segment ID");
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public void addObserver(SegmentObserver observer) {
        if (observer != null) observers.add(observer);
    }

    public void removeObserver(SegmentObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        observers.forEach(observer -> observer.segmentUpdated(this));
    }

    public void assignUser(String userId) {
        if (!assignedUsers.contains(userId)) {
            assignedUsers.add(userId);
            notifyObservers();
        }
    }

    public List<String> getAssignedUsers() {
        return Collections.unmodifiableList(assignedUsers); // safe read-only
    }

    public void setDescription(String newDescription) {
        if (!Objects.equals(description, newDescription)) {
            this.description = newDescription;
            notifyObservers();
        }
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return String.format("%s (%s): %s\nAssigned Users: %s",
                name, id, description, assignedUsers);
    }
}
