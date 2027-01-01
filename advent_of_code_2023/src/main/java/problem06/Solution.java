package problem06;

public class Solution {
    public long countRecordBeatingWays(Race race) {
        long result = 0;
        for (int timePressed = 0; timePressed <= race.time(); timePressed++) {
            long distanceTravelled = timePressed * (race.time() - timePressed);
            if (distanceTravelled > race.distance()) {
                result++;
            }
        }
        return result;
    }

    public long countAndMultipyRecordBeatingWays(PuzzleInput puzzleInput) {
        long result = countRecordBeatingWays(puzzleInput.races().get(0));
        for (int i = 1; i < puzzleInput.races().size(); i++) {
            long ways = countRecordBeatingWays(puzzleInput.races().get(i));
            result *= ways;
        }
        return result;
    }
}
