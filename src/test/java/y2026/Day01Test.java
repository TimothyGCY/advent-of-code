package y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.bleckshiba.y2026.Day01;

public class Day01Test {
  private static final String DATA = """
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76""";

  private static Day01 solution;

  @BeforeAll
  static void setUp() {
    solution = new Day01(Arrays.stream(DATA.split("\n")).toList());
  }

  @Test
  void solvePart1() {
    assertEquals(186276, solution.solvePart1());
  }

  @Test
  void solvePart2() {
    assertEquals(193050, solution.solvePart2());
  }
}
