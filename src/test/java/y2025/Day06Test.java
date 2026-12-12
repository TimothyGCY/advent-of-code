package y2025;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.bleckshiba.FileUtil;
import com.bleckshiba.y2025.Day06;

public class Day06Test {
  private static Day06 solution;

  @BeforeAll
  static void setup() throws IOException {
    solution = new Day06(FileUtil.readFile(2025, 6));
  }

  @Test
  void testSolvePart1() {
    assertEquals(4_277_556, solution.solvePart1());
  }

  @Test
  void testSolvePart2() {
    assertEquals(3_263_827, solution.solvePart2());
  }
}
