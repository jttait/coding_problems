package problem06;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void shouldBe4forFirstAdventOfCodeExample() {
        Solution solution = new Solution();
        Race race = new Race(7, 9);
        long result = solution.countRecordBeatingWays(race);
        Assertions.assertEquals(4, result);
    }

    @Test
    void shouldBe8forSecondAdventOfCodeExample() {
        Solution solution = new Solution();
        Race race = new Race(15, 40);
        long result = solution.countRecordBeatingWays(race);
        Assertions.assertEquals(8, result);
    }

    @Test
    void shouldBe8forThirdAdventOfCodeExample() {
        Solution solution = new Solution();
        Race race = new Race(30, 200);
        long result = solution.countRecordBeatingWays(race);
        Assertions.assertEquals(9, result);
    }

    @Test
    void shouldBe288forAdventOfCodeExample() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem06_example.txt");
        Solution solution = new Solution();
        long result = solution.countAndMultipyRecordBeatingWays(puzzleInput);
        Assertions.assertEquals(288, result);
    }

    @Test
    void shouldBe503424forAdventOfCodeInput() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem06_input.txt");
        Solution solution = new Solution();
        long result = solution.countAndMultipyRecordBeatingWays(puzzleInput);
        Assertions.assertEquals(503424, result);
    }

    @Test
    void shouldBe503424forAdventOfCodeExampleWithCorrectKerning() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.readAndCorrectKerning("problem06_example.txt");
        Solution solution = new Solution();
        long result = solution.countAndMultipyRecordBeatingWays(puzzleInput);
        Assertions.assertEquals(71503, result);
    }

    @Test
    void shouldBe32607562forAdventOfCodeInputWithCorrectKerning() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.readAndCorrectKerning("problem06_input.txt");
        Solution solution = new Solution();
        long result = solution.countAndMultipyRecordBeatingWays(puzzleInput);
        Assertions.assertEquals(32607562, result);
    }
}