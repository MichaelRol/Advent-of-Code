package org.michaelrol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Day2 implements Day {

  private final List<Integer> input = new ArrayList<>();

  public Day2(String inputPath) {
    ClassLoader classLoader = Day2.class.getClassLoader();
    try (InputStream inputStream = classLoader.getResourceAsStream(inputPath)) {
      // Use BufferedReader to read the content of the file
      BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
      reader.readLine().chars().forEach(input::add);
    } catch (IOException ex) {
      System.out.println("File with path: " + inputPath + " could not be read.");
      System.exit(1);
    }
  }

  @Override
  public long Part1() {
    return calculateDistances(input);
  }

  @Override
  public long Part2() {
    HashMap<Integer, Integer> counts = new HashMap<>();
    for (int i : input) {
      counts.compute(i, (key, value) -> value == null ? 1 : ++value);
    }
    List<Integer> sortedKeys = new ArrayList<>(counts.keySet().stream()
        .filter(x -> x != 'r')
        .sorted(Comparator.comparing(Day2::mapToPosition).reversed())
        .toList());
    sortedKeys.addFirst((int) 'r');

    int total = 0;
    total += counts.values().stream().mapToInt(value -> (value - 1) * 6).sum();
    total += calculateDistances(sortedKeys);

    return total;
  }

  private int calculateDistances(List<Integer> input) {
    int current = 0;
    int total = 0;
    for (int i : input) {
      int next = mapToPosition(i);
      int distance = calculateDistance(current, next);
      current = next;
      total += distance;
    }
    return total;
  }

  private static int calculateDistance(int current, int next) {
    return next == current ? 6 : (next - current + 6) % 6;
  }

  private static int mapToPosition(int i) {
    return switch(i) {
      case 'r' -> 0;
      case 'o' -> 1;
      case 'y' -> 2;
      case 'g' -> 3;
      case 'b' -> 4;
      case 'v' -> 5;
      default -> throw new IllegalArgumentException("Unknown value: " + Character.toString(i));
    };
  }

}
