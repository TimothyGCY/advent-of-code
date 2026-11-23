package com.bleckshiba.y2025;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.bleckshiba.FileUtil;
import com.bleckshiba.Pair;
import com.bleckshiba.Solution;

public class Day05 extends Solution<Long> {
  private final List<String> input;

  public Day05(List<String> input) {
    this.input = input;
  }

  static void main() throws IOException {
    List<String> data = FileUtil.readFile(2025, 5);
    Solution<Long> solution = new Day05(data);
    System.out.println(solution.solvePart1());
    System.out.println(solution.solvePart2());
  }

  @Override
  public Long solvePart1() {
    ValueType type = ValueType.range;
    long count = 0;
    final List<Pair<Long, Long>> ranges = new ArrayList<>();
    for (String line : input) {
      if (line.isBlank()) {
        type = ValueType.id;
        continue;
      }

      if (ValueType.range.equals(type)) {
        String[] parts = line.split("-");
        long start = Long.parseLong(parts[0]);
        long end = Long.parseLong(parts[1]);
        ranges.add(new Pair<>(start, end));
      } else {
        long id = Long.parseLong(line);
        if (ranges.stream().anyMatch(p -> p.left() <= id && p.right() >= id)) {
          count++;
        }
      }
    }
    return count;
  }

  @Override
  public Long solvePart2() {
    final List<Range> ranges = new ArrayList<>();
    for (final String line : input) {
      if (line.isBlank())
        break;
      final String[] parts = line.split("-");
      ranges.add(new Range(Long.parseLong(parts[0]), Long.parseLong(parts[1])));
    }

    long total = 0;
    if (ranges.isEmpty())
      return total;

    List<Range> sorted = new ArrayList<>(ranges);
    sorted.sort(Comparator.comparingLong(Range::start).thenComparingLong(Range::end));

    long curStart = sorted.getFirst().start();
    long curEnd = sorted.getFirst().end();

    for (int i = 1; i < sorted.size(); i++) {
      Range next = sorted.get(i);
      if (next.start() <= curEnd || next.start() <= curEnd + 1) {
        curEnd = Math.max(curEnd, next.end());
      } else {
        total += (curEnd - curStart + 1);
        curStart = next.start();
        curEnd = next.end();
      }
    }
    total += (curEnd - curStart + 1);
    return total;
  }

  private record Range(long start, long end) {
  }


  private enum ValueType {
    range,
    id
  }
}
