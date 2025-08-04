import java.util.*;

public class SegmentManager {
    private final Map<String, AudienceSegment> segments = new HashMap<>();
    private final Map<String, String> userSegmentMap = new HashMap<>();
    private final List<SegmentObserver> globalObservers = new ArrayList<>();

    public void createSegment(AudienceSegment segment) {
        segments.put(segment.getId(), segment);
        globalObservers.forEach(segment::addObserver);
    }

    public void addObserver(SegmentObserver observer) {
        if (observer != null) {
            globalObservers.add(observer);
            segments.values().forEach(seg -> seg.addObserver(observer));
        }
    }

    public void assignUserToSegment(String userId, String segmentId) {
        AudienceSegment segment = segments.get(segmentId);
        if (segment != null) {
            userSegmentMap.put(userId, segmentId);
            segment.assignUser(userId); // Will notify observers
            System.out.println("User " + userId + " assigned to segment " + segmentId);
        } else {
            System.out.println("Segment not found");
        }
    }

    public void editSegmentDescription(String segmentId, String newDescription) {
        AudienceSegment segment = segments.get(segmentId);
        if (segment != null) {
            segment.setDescription(newDescription); // Will notify observers
        } else {
            System.out.println("Segment not found");
        }
    }

    public void listSegments() {
        if (segments.isEmpty()) {
            System.out.println("No segments available");
            return;
        }

        System.out.println("\nAvailable Segments:");
        segments.values().forEach(System.out::println);
    }

    public AudienceSegment getSegment(String segmentId) {
        return segments.get(segmentId);
    }
}
