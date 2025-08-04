public class SegmentLogger implements SegmentObserver {
    @Override
    public void segmentUpdated(AudienceSegment segment) {
        System.out.println("[LOG] Segment updated:");
        System.out.println(segment);
    }
}
