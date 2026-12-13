package problem05;

public record Mapping(Range sourceRange, long offset) {
    public long map(long num) {
        return num + offset;
    }

    public Range map(Range range) {
        return new Range(range.start() + offset, range.end() + offset);
    }
}
