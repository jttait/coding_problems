package problem05;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ReaderTest {
    @Test
    void name() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_example.txt");
        Assertions.assertEquals(50, puzzleInput.seedToSoil().getDestinationFromSource(98));
        Assertions.assertEquals(0, puzzleInput.soilToFertilizer().getDestinationFromSource(15));
        System.out.println(puzzleInput);
    }
}