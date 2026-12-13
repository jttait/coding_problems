package problem05;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Reader {
    private final List<Long> seeds;
    private final List<Mapping> seedToSoil;
    private final List<Mapping> soilToFertilizer;
    private final List<Mapping> fertilizerToWater;
    private final List<Mapping> waterToLight;
    private final List<Mapping> lightToTemperature;
    private final List<Mapping> temperatureToHumidity;
    private final List<Mapping> humidityToLocation;

    public Reader() {
        this.seeds = new ArrayList<>();
        this.seedToSoil = new ArrayList<>();
        this.soilToFertilizer = new ArrayList<>();
        this.fertilizerToWater = new ArrayList<>();
        this.waterToLight = new ArrayList<>();
        this.lightToTemperature = new ArrayList<>();
        this.temperatureToHumidity = new ArrayList<>();
        this.humidityToLocation = new ArrayList<>();
    }

    public PuzzleInput read(String filename) throws Exception {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename);
        InputStreamReader streamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
        BufferedReader reader = new BufferedReader(streamReader);

        List<String> lines = new ArrayList<>();
        for (String line; (line = reader.readLine()) != null;) {
            lines.add(line);
        }

        int i = 0;

        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(lines.get(i));
        while(matcher.find()) {
            seeds.add(Long.parseLong(matcher.group()));
        }

        i = populateMap(i, seedToSoil, "seed-to-soil", lines);
        i = populateMap(i, soilToFertilizer, "soil-to-fertilizer", lines);
        i = populateMap(i, fertilizerToWater, "fertilizer-to-water", lines);
        i = populateMap(i, waterToLight, "water-to-light", lines);
        i = populateMap(i, lightToTemperature, "light-to-temperature", lines);
        i = populateMap(i, temperatureToHumidity, "temperature-to-humidity", lines);
        populateMap(i, humidityToLocation, "humidity-to-location", lines);

        return new PuzzleInput(
                seeds,
                new Mappings(seedToSoil),
                new Mappings(soilToFertilizer),
                new Mappings(fertilizerToWater),
                new Mappings(waterToLight),
                new Mappings(lightToTemperature),
                new Mappings(temperatureToHumidity),
                new Mappings(humidityToLocation)
        );
    }

    private int populateMap(int i, List<Mapping> mappings, String name, List<String> lines) {
        Pattern pattern = Pattern.compile("(\\d+) (\\d+) (\\d+)");
        while(!lines.get(i).equals(name + " map:")) {
            i++;
        }
        i++;
        while(i < lines.size() && !lines.get(i).isBlank()) {
            Matcher matcher = pattern.matcher(lines.get(i));
            while(matcher.find()) {
                long destinationStart = Long.parseLong(matcher.group(1));
                long sourceStart = Long.parseLong(matcher.group(2));
                long length = Long.parseLong(matcher.group(3));
                mappings.add(new Mapping(new Range(sourceStart, sourceStart + length - 1), destinationStart - sourceStart));
            }
            i++;
        }
        return i;
    }
}
