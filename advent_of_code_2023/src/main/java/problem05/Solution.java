package problem05;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    private final Mappings seedToSoil;
    private final Mappings soilToFertilizer;
    private final Mappings fertilizerToWater;
    private final Mappings waterToLight;
    private final Mappings lightToTemperature;
    private final Mappings temperatureToHumidity;
    private final Mappings humidityToLocation;

    public Solution(Mappings seedToSoil, Mappings soilToFertilizer, Mappings fertilizerToWater, Mappings waterToLight, Mappings lightToTemperature, Mappings temperatureToHumidity, Mappings humidityToLocation) {
        this.seedToSoil = seedToSoil;
        this.soilToFertilizer = soilToFertilizer;
        this.fertilizerToWater = fertilizerToWater;
        this.waterToLight = waterToLight;
        this.lightToTemperature = lightToTemperature;
        this.temperatureToHumidity = temperatureToHumidity;
        this.humidityToLocation = humidityToLocation;
    }

    public long getLocationFromSeed(long seed) {
        long soil = seedToSoil.getDestinationFromSource(seed);
        long fertilizer = soilToFertilizer.getDestinationFromSource(soil);
        long water = fertilizerToWater.getDestinationFromSource(fertilizer);
        long light = waterToLight.getDestinationFromSource(water);
        long temperature = lightToTemperature.getDestinationFromSource(light);
        long humidity = temperatureToHumidity.getDestinationFromSource(temperature);
        return humidityToLocation.getDestinationFromSource(humidity);
    }

    public long findLowestLocationFromSeedsPartOne(List<Long> seeds) {
        long result = Long.MAX_VALUE;
        for (long seed : seeds) {
            long location = getLocationFromSeed(seed);
            result = Long.min(result, location);
        }
        return result;
    }

    public long findLowestLocationFromSeedsPartTwo(List<Long> inputValues) {
        List<Range> seeds = new ArrayList<>();
        for (int i = 0; i < inputValues.size(); i += 2) {
            long start = inputValues.get(i);
            long length = inputValues.get(i+1);
            seeds.add(new Range(start, start + length));
        }
        List<Range> soils = seedToSoil.getNextRanges(seeds);
        List<Range> fertilizers = soilToFertilizer.getNextRanges(soils);
        List<Range> waters = fertilizerToWater.getNextRanges(fertilizers);
        List<Range> lights = waterToLight.getNextRanges(waters);
        List<Range> temperatures = lightToTemperature.getNextRanges(lights);
        List<Range> humidities = temperatureToHumidity.getNextRanges(temperatures);
        List<Range> locations = humidityToLocation.getNextRanges(humidities);
        return locations.stream()
                .map(Range::start)
                .min(Long::compareTo)
                .orElse(Long.MAX_VALUE);
    }
}
