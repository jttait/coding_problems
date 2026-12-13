package problem05;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SolutionTest {

    @Test
    void shouldBeOneWhenAllMapsAreFromOneToOne() {
        Solution solution = new Solution(
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L))),
                new Mappings(List.of(new Mapping(new Range(1, 1), 0L)))
        );
        long result = solution.getLocationFromSeed(1);
        Assertions.assertEquals(1, result);
    }

    @Test
    void shouldBeSameWhenNothingIsMapped() {
        Solution solution = new Solution(
                new Mappings(List.of()),
                new Mappings(List.of()),
                new Mappings(List.of()),
                new Mappings(List.of()),
                new Mappings(List.of()),
                new Mappings(List.of()),
                new Mappings(List.of())
        );
        long result = solution.getLocationFromSeed(1);
        Assertions.assertEquals(1, result);
    }

    @Test
    void shouldBe82forAdventOfCodeExampleAndSeedOf79() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_example.txt");
        Solution solution = new Solution(
                puzzleInput.seedToSoil(),
                puzzleInput.soilToFertilizer(),
                puzzleInput.fertilizerToWater(),
                puzzleInput.waterToLight(),
                puzzleInput.lightToTemperature(),
                puzzleInput.temperatureToHumidity(),
                puzzleInput.humidityToLocation()
        );
        long result = solution.getLocationFromSeed(79);
        Assertions.assertEquals(82, result);
    }

    @Test
    void shouldBe35forAdventOfCodeExampleAndSeeds() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_example.txt");
        Solution solution = new Solution(
                puzzleInput.seedToSoil(),
                puzzleInput.soilToFertilizer(),
                puzzleInput.fertilizerToWater(),
                puzzleInput.waterToLight(),
                puzzleInput.lightToTemperature(),
                puzzleInput.temperatureToHumidity(),
                puzzleInput.humidityToLocation()
        );
        long result = solution.findLowestLocationFromSeedsPartOne(puzzleInput.seeds());
        Assertions.assertEquals(35, result);
    }

    @Test
    void shouldBe486613012forAdventOfCodeInputPartOne() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_input.txt");
        Solution solution = new Solution(
                puzzleInput.seedToSoil(),
                puzzleInput.soilToFertilizer(),
                puzzleInput.fertilizerToWater(),
                puzzleInput.waterToLight(),
                puzzleInput.lightToTemperature(),
                puzzleInput.temperatureToHumidity(),
                puzzleInput.humidityToLocation()
        );
        long result = solution.findLowestLocationFromSeedsPartOne(puzzleInput.seeds());
        Assertions.assertEquals(486613012, result);
    }

    @Test
    void shouldBe46forAdventOfCodeExamplePartTwo() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_example.txt");
        Solution solution = new Solution(
                puzzleInput.seedToSoil(),
                puzzleInput.soilToFertilizer(),
                puzzleInput.fertilizerToWater(),
                puzzleInput.waterToLight(),
                puzzleInput.lightToTemperature(),
                puzzleInput.temperatureToHumidity(),
                puzzleInput.humidityToLocation()
        );
        long result = solution.findLowestLocationFromSeedsPartTwo(puzzleInput.seeds());
        Assertions.assertEquals(46, result);
    }

    @Test
    void shouldBe56931769forAdventOfCodeInputPartTwo() throws Exception {
        Reader reader = new Reader();
        PuzzleInput puzzleInput = reader.read("problem05_input.txt");
        Solution solution = new Solution(
                puzzleInput.seedToSoil(),
                puzzleInput.soilToFertilizer(),
                puzzleInput.fertilizerToWater(),
                puzzleInput.waterToLight(),
                puzzleInput.lightToTemperature(),
                puzzleInput.temperatureToHumidity(),
                puzzleInput.humidityToLocation()
        );
        long result = solution.findLowestLocationFromSeedsPartTwo(puzzleInput.seeds());
        Assertions.assertEquals(56931769L, result);
    }
}
