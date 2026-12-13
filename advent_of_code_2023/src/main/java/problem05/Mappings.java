package problem05;

import java.util.ArrayList;
import java.util.List;

public record Mappings(List<Mapping> mappings) {
    public long getDestinationFromSource(long source) {
        for (Mapping mapping : mappings) {
            if (mapping.sourceRange().isInRange(source)) {
                return mapping.map(source);
            }
        }
        return source;
    }

    public List<Range> getNextRanges(List<Range> ranges) {
        List<Range> result = new ArrayList<>();
        for (Mapping mapping : mappings) {
            List<Range> r = new ArrayList<>();
            for (Range range : ranges) {
                if (range.isOverlapping(mapping.sourceRange())) {
                    result.add(mapping.map(range.getOverlappingRange(mapping.sourceRange())));
                    r.addAll(range.getNonOverlappingRanges(mapping.sourceRange()));
                } else {
                    r.add(range);
                }
            }
            ranges = List.copyOf(r);
        }
        result.addAll(ranges);
        return result;
    }
}
