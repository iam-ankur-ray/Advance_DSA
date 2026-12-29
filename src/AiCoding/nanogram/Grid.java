package AiCoding;

import java.util.*;

public class Grid {
    public static boolean isLineValid(int[] line, int[] clue) {
        List<Integer> groups = new ArrayList<>();
        int count = 0;
        for (int cell : line) {
            if (cell == 1) {
                count++;
            } else {
                if (count > 0) {
                    groups.add(count);
                }
                // BUG
            }
        }
        if (count > 0) {
            groups.add(count);
        }
        if (groups.size() != clue.length) {
            return false;
        }
        for (int i = 0; i < clue.length; i++) {
            if (groups.get(i) != clue[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[][] createEmptyGrid(int rows, int cols) {
        int[][] grid = new int[rows][cols];
        for (int[] row : grid) {
            Arrays.fill(row, -1);
        }
        return grid;
    }

    public static void printGrid(int[][] grid) {
        Map<Integer, Character> symbols = new HashMap<>();
        symbols.put(1, '#');
        symbols.put(0, '.');
        symbols.put(-1, '?');
        for (int[] row : grid) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < row.length; i++) {
                if (i > 0)
                    sb.append(' ');
                sb.append(symbols.getOrDefault(row[i], '?'));
            }
            System.out.println(sb.toString());
        }
    }
}
