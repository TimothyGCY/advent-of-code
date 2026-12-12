package com.bleckshiba.y2025;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import com.bleckshiba.FileUtil;
import com.bleckshiba.Solution;

public class Day06 extends Solution<Long> {
  private static final Logger LOG = Logger.getLogger(Day06.class.getSimpleName());

  private final List<String> input;

  public Day06(final List<String> input) {
    this.input = input;
  }

  static void main() throws IOException {
    List<String> input = FileUtil.readFile(2025, 6);
    Day06 solution = new Day06(input);
    LOG.info(String.valueOf(solution.solvePart1()));
    LOG.info(String.valueOf(solution.solvePart2()));
  }

  @Override
  public Long solvePart1() {
    int numRows = input.size() - 1;
    List<long[]> rows = new ArrayList<>(numRows);

    for (int i = 0; i < numRows; i++) {
      String[] tokens = input.get(i).trim().split("\\s+");
      long[] parsed = new long[tokens.length];
      for (int c = 0; c < tokens.length; c++) {
        parsed[c] = Long.parseLong(tokens[c]);
      }
      rows.add(parsed);
    }

    String[] operators = input.getLast().trim().split("\\s+");
    long total = 0L;

    for (int col = 0; col < operators.length; col++) {
      String op = operators[col];
      long subtotal = rows.getFirst()[col];
      for (int row = 1; row < numRows; row++) {
        long val = rows.get(row)[col];
        if ("+".equals(op)) {
          subtotal += val;
        } else if ("*".equals(op)) {
          subtotal *= val;
        }
      }
      total += subtotal;
    }

    return total;
  }

  @Override
  public Long solvePart2() {
    int maxLength =
      input.stream().mapToInt(String::length).max().orElse(0);

    List<String> padded = input.stream().map(s -> StringUtils.rightPad(s, maxLength, " ")).toList();
    int numberRows = padded.size() - 1;
    String opLine = padded.getLast();

    long total = 0L;
    Long[] groupNums = new Long[numberRows];
    int count = 0;

    for (int col = maxLength - 1; col >= 0; col--) {
      long columnValue = 0L;
      boolean hasDigit = false;

      for (int row = 0; row < numberRows; row++) {
        char c = padded.get(row).charAt(col);
        if (c >= '0' && c <= '9') {
          columnValue = columnValue * 10L + (c - '0');
          hasDigit = true;
        }
      }

      if (!hasDigit) {
        count = 0;
        continue;
      }

      groupNums[count++] = columnValue;
      char op = opLine.charAt(col);

      if (op == '+') {
        total += sumTotal(groupNums, count);
        count = 0;
      } else if (op == '*') {
        total += productTotal(groupNums, count);
        count = 0;
      }
    }

    return total;
  }

  private long sumTotal(final Long[] nums, final int breakpoint) {
    final List<Long> list = Arrays.stream(nums).toList().subList(0, breakpoint);
    return list.stream().reduce(0L, Long::sum);
  }

  private long productTotal(final Long[] nums, final int breakpoint) {
    final List<Long> list = Arrays.stream(nums).toList().subList(0, breakpoint);
    return list.stream().reduce(1L, (a, b) -> a * b);
  }
}
