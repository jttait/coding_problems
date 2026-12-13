package problem05;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RangeTest {
    @Test
    void shouldBeInRangeWhenInMiddleOfRange() {
        Range range = new Range(10, 20);
        Assertions.assertTrue(range.isInRange(15));
    }

    @Test
    void shouldBeInRangeWhenOnLowerBound() {
        Range range = new Range(10, 20);
        Assertions.assertTrue(range.isInRange(10));
    }

    @Test
    void shouldBeInRangeWhenOnUpperBound() {
        Range range = new Range(10, 20);
        Assertions.assertTrue(range.isInRange(20));
    }

    @Test
    void shouldBeOutOfRangeWhenBelowLowerBound() {
        Range range = new Range(10, 20);
        Assertions.assertFalse(range.isInRange(9));
    }

    @Test
    void shouldBeOutOfRangeAboveOnUpperBound() {
        Range range = new Range(10, 20);
        Assertions.assertFalse(range.isInRange(21));
    }

//  AA
//    BB
    @Test
    void shouldBeNonOverlappingWhen01and23() {
        Range a = new Range(0, 1);
        Range b = new Range(2, 3);
        Assertions.assertFalse(a.isOverlapping(b));
    }

//    AA
//  BB
    @Test
    void shouldBeNonOverlappingWhen23and01() {
        Range a = new Range(2, 3);
        Range b = new Range(0, 1);
        Assertions.assertFalse(a.isOverlapping(b));
    }

//  AA
//   BB
    @Test
    void shouldBeNonOverlappingWhen02and13() {
        Range a = new Range(0, 2);
        Range b = new Range(1, 3);
        Assertions.assertTrue(a.isOverlapping(b));
    }

//   AA
//  BB
    @Test
    void shouldBeNonOverlappingWhen13and02() {
        Range a = new Range(1, 3);
        Range b = new Range(0, 2);
        Assertions.assertTrue(a.isOverlapping(b));
    }

//  AA
//  BB
    @Test
    void shouldBeNonOverlappingWhen01and01() {
        Range a = new Range(0, 1);
        Range b = new Range(0, 1);
        Assertions.assertTrue(a.isOverlapping(b));
    }

//  AA
//   BB
    @Test
    void shouldBeNonOverlappingWhen01and10() {
        Range a = new Range(0, 1);
        Range b = new Range(1, 0);
        Assertions.assertFalse(a.isOverlapping(b));
    }
}