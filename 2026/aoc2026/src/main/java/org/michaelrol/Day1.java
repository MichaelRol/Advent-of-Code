package org.michaelrol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 implements Day {

  private final List<Integer> input = new ArrayList<>();

  public Day1(String inputPath) {
    ClassLoader classLoader = Day1.class.getClassLoader();
    try (InputStream inputStream = classLoader.getResourceAsStream(inputPath)) {
      // Use BufferedReader to read the content of the file
      BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
      reader.lines().map(Integer::parseInt).forEach(input::add);
    } catch (IOException ex) {
      System.out.println("File with path: " + inputPath + " could not be read.");
      System.exit(1);
    }
  }

  @Override
  public long Part1() {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int i : input) {
      map.compute(i, (key, value) -> value == null ? 1 : ++value);
    }

    return map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .mapToInt(Map.Entry::getKey)
        .limit(3)
        .reduce(1, (a, b) -> a * b);
  }

  @Override
  public long Part2() {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int i : input) {
      map.compute(i, (key, value) -> value == null ? 1 : ++value);
    }

    return map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .mapToInt(Map.Entry::getKey)
        .limit(3)
        .reduce(1, (a, b) -> a * b);
  }

}
