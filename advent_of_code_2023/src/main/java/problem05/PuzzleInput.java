package problem05;

import java.util.List;

public record PuzzleInput(
        List<Long> seeds,
        Mappings seedToSoil,
        Mappings soilToFertilizer,
        Mappings fertilizerToWater,
        Mappings waterToLight,
        Mappings lightToTemperature,
        Mappings temperatureToHumidity,
        Mappings humidityToLocation
) {}
