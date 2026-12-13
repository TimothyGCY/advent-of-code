package com.bleckshiba.y2026;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.bleckshiba.FileUtil;
import com.bleckshiba.Solution;

public class Day01 extends Solution<Long> {
  private final Map<String, Long> occurrence;

  public Day01(final List<String> input) {
    occurrence = new TreeMap<>();
    for (final String chunk : input) {
      long count = occurrence.getOrDefault(chunk, 0L);
      occurrence.put(chunk, count + 1);
    }
  }

  static void main() throws IOException {
    Solution<Long> solution = new Day01(FileUtil.readFile(2026, 1));
    System.out.println(solution.solvePart1());
    System.out.println(solution.solvePart2());
  }

  @Override
  public Long solvePart1() {
    return occurrence.entrySet().stream().sorted((a, b) -> b.getValue().compareTo(a.getValue()))
      .toList()
      .subList(0, 3).stream().map(a -> Long.parseLong(a.getKey())).reduce(1L, (a, b) -> a * b);
  }

  @Override
  public Long solvePart2() {
    return occurrence.entrySet().stream().sorted(Map.Entry.comparingByValue())
      .toList()
      .subList(0, 3).stream().map(a -> Long.parseLong(a.getKey())).reduce(1L, (a, b) -> a * b);
  }
}
