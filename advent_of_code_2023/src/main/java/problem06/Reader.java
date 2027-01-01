package problem06;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Reader {

    public PuzzleInput read(String filename) throws Exception {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename);
        InputStreamReader streamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
        BufferedReader bufferedReader = new BufferedReader(streamReader);

        String timesLine = bufferedReader.readLine();
        String distancesLine = bufferedReader.readLine();

        String[] timesSplitted = timesLine.split("\\s+");
        List<Integer> times = new ArrayList<>();
        for (int i = 1; i < timesSplitted.length; i++) {
            times.add(Integer.parseInt(timesSplitted[i]));
        }

        String[] distancesSplitted = distancesLine.split("\\s+");
        List<Integer> distances = new ArrayList<>();
        for (int i = 1; i < distancesSplitted.length; i++) {
            distances.add(Integer.parseInt(distancesSplitted[i]));
        }

        List<Race> races = new ArrayList<>();
        for (int i = 0; i < times.size(); i++) {
            races.add(new Race(times.get(i), distances.get(i)));
        }

        return new PuzzleInput(races);
    }

    public PuzzleInput readAndCorrectKerning(String filename) throws Exception {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename);
        InputStreamReader streamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
        BufferedReader bufferedReader = new BufferedReader(streamReader);

        String timesLine = bufferedReader.readLine();
        String distancesLine = bufferedReader.readLine();

        String[] timesSplitted = timesLine.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < timesSplitted.length; i++) {
            sb.append(timesSplitted[i]);
        }
        long time = Long.parseLong(sb.toString());

        String[] distancesSplitted = distancesLine.split("\\s+");
        sb = new StringBuilder();
        for (int i = 1; i < distancesSplitted.length; i++) {
            sb.append(distancesSplitted[i]);
        }
        long distance = Long.parseLong(sb.toString());

        return new PuzzleInput(List.of(new Race(time, distance)));
    }
}
