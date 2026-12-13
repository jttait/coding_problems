package problem05;

import java.util.ArrayList;
import java.util.List;

public record Range(long start, long end) {
    public boolean isInRange(long num) {
        return num >= start && num <= end;
    }

    public boolean isOverlapping(Range otherRange) {
        long overlapStart = Math.max(start, otherRange.start());
        long overlapEnd = Math.min(end, otherRange.end());
        return overlapEnd >= overlapStart;
    }

    public Range getOverlappingRange(Range otherRange) {
        long overlapStart = Math.max(start, otherRange.start());
        long overlapEnd = Math.min(end, otherRange.end());
        return new Range(overlapStart, overlapEnd);
    }

    public List<Range> getNonOverlappingRanges(Range otherRange) {
        long overlapStart = Math.max(start, otherRange.start());
        long overlapEnd = Math.min(end, otherRange.end());
        List<Range> result = new ArrayList<>();
        if (start != overlapStart) {
            result.add(new Range(start, overlapStart - 1));
        }
        if (end != overlapEnd) {
            result.add(new Range(overlapEnd + 1, end));
        }
        return result;
    }
}
