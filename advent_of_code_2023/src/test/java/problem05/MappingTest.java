package problem05;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MappingTest {
    @Test
    void name() {
        Mapping mapping = new Mapping(new Range(10, 20), 30);
        Assertions.assertEquals(45, mapping.map(15));
    }
}