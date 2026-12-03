package org.michaelrol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Improvement note: It is a sparse grid. When dealing with sparse grids, it is better to collect the coords of all
 * the #s and then iterate over pairs of them that scanning the whole grid.
 */
public class Day3 implements Day {

  private char[][] input = new char[0][];

  public Day3(String inputPath) {
    ClassLoader classLoader = Day1.class.getClassLoader();
    try (InputStream inputStream = classLoader.getResourceAsStream(inputPath)) {
      // Use BufferedReader to read the content of the file
      BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
      input = reader.lines().map(String::toCharArray).toArray(char[][]::new);
    } catch (IOException ex) {
      System.out.println("File with path: " + inputPath + " could not be read.");
      System.exit(1);
    }
  }

  @Override
  public long Part1() {
    long squares = 0;
    for (int i = 0; i < input.length; i++) {
      for (int j = 0; j < input.length; j++) {
        char topLeft = input[i][j];
        if (topLeft == '#') {
          int size = 1;
          while (i + size < input.length && j + size < input.length) {
            if (input[i + size][j + size] == '#' &&
                input[i][j + size] == '#' &&
                input[i + size][j] == '#') {
              squares++;
            }
            size++;
          }
        }
      }
    }
    return squares;
  }

  @Override
  public long Part2() {
    long squares = 0;
    for (int i = 0; i < input.length; i++) {
      for (int j = 0; j < input.length; j++) {
        char topLeft = input[i][j];
        if (topLeft == '#') {
          for (int x = 0; x <= j; x++) {
            int maxY = Math.min(input.length - j, input.length - i - x);
            for (int y = 1; y < maxY; y++) {
              int topRightX = i + x;
              int topRightY = j + y;
              if (input[topRightX][topRightY] == '#') {
                int bottomRightX = topRightX + y;
                int bottomRightY = topRightY - x;
                if (input[bottomRightX][bottomRightY] == '#') {
                  int bottomLeftX = bottomRightX - x;
                  int bottomLeftY = bottomRightY - y;
                  if (input[bottomLeftX][bottomLeftY] == '#') {
                    squares++;
                  }
                }
              }
            }
          }
        }
      }
    }
    return squares;
  }

}
