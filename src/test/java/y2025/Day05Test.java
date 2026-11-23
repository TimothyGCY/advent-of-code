package y2025;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.bleckshiba.y2025.Day05;

class Day05Test {

  private static final String INPUT = """
    3-5
    10-14
    16-20
    12-18
    
    1
    5
    8
    11
    17
    32
    """;

  private static Day05 solution;

  @BeforeAll
  static void setup() {
    solution = new Day05(INPUT.lines().toList());
  }

  @Test
  void testSolvePart1() {
    assert solution.solvePart1() == 3;
  }

  @Test
  void testSolvePart2() {
    assert solution.solvePart2() == 14;
  }
}
