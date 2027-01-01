package problem06;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ReaderTest {
    @Test
    void shouldBeTimeOf7forFirstAdventOfCodeExample() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem06_example.txt");
        Assertions.assertEquals(7, puzzleInput.races().get(0).time());
    }

    @Test
    void shouldBeDistanceOf9forFirstAdventOfCodeExample() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem06_example.txt");
        Assertions.assertEquals(9, puzzleInput.races().get(0).distance());
    }

    @Test
    void shouldBeTimeOf71530forFirstAdventOfCodeExampleAndCorrectedKerning() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.readAndCorrectKerning("problem06_example.txt");
        Assertions.assertEquals(71530, puzzleInput.races().get(0).time());
    }

    @Test
    void shouldBeDistanceOf940200forFirstAdventOfCodeExampleAndCorrectedKerning() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.readAndCorrectKerning("problem06_example.txt");
        Assertions.assertEquals(940200, puzzleInput.races().get(0).distance());
    }
}