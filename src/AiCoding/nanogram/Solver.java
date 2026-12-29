package AiCoding;

import java.util.*;

public class Solver {
    public static List<int[]> generatePossibilities(int length, int[] clue) {
        if (clue.length == 0 || (clue.length == 1 && clue[0] == 0)) {
            List<int[]> result = new ArrayList<>();
            result.add(new int[length]);
            return result;
        }

        List<int[]> results = new ArrayList<>();
        place(0, 0, new int[0], length, clue, results);
        return results;
    }

    private static void place(int pos, int clueIdx, int[] line,
                               int length, int[] clue, List<int[]> results) {
        if (clueIdx == clue.length) {
            int[] result = Arrays.copyOf(line, length);
            // rest is already 0
            if (result.length == length) {
                results.add(result);
            }
            return;
        }

        int groupSize = clue[clueIdx];
        // BUG
        int start = pos;
        for (int startPos = start; startPos <= length - groupSize; startPos++) {
            int[] newLine = new int[startPos - pos + groupSize + line.length];
            System.arraycopy(line, 0, newLine, 0, line.length);
            // Fill zeros for gap
            // (already 0 by default)
            // Fill ones for group
            for (int i = 0; i < groupSize; i++) {
                newLine[line.length + (startPos - pos) + i] = 1;
            }
            place(startPos + groupSize, clueIdx + 1, newLine, length, clue, results);
        }
    }

    public static int[][] solveBruteforce(int[][] rowClues, int[][] colClues) {
        int rows = rowClues.length;
        int cols = colClues.length;
        int[][] grid = new int[rows][cols];

        if (solveBF(grid, 0, rows, cols, rowClues, colClues)) {
            return grid;
        }
        return new int[0][0];
    }

    private static boolean isValid(int[][] grid, int rows, int cols,
                                    int[][] rowClues, int[][] colClues) {
        for (int r = 0; r < rows; r++) {
            if (!Grid.isLineValid(grid[r], rowClues[r])) return false;
        }
        for (int c = 0; c < cols; c++) {
            int[] col = new int[rows];
            for (int r = 0; r < rows; r++) col[r] = grid[r][c];
            if (!Grid.isLineValid(col, colClues[c])) return false;
        }
        return true;
    }

    private static boolean solveBF(int[][] grid, int pos, int rows, int cols,
                                    int[][] rowClues, int[][] colClues) {
        if (pos == rows * cols) {
            return isValid(grid, rows, cols, rowClues, colClues);
        }
        int r = pos / cols;
        int c = pos % cols;
        for (int val = 0; val <= 1; val++) {
            grid[r][c] = val;
            if (solveBF(grid, pos + 1, rows, cols, rowClues, colClues)) {
                return true;
            }
        }
        grid[r][c] = 0;
        return false;
    }

    public static int[][] solve(int[][] rowClues, int[][] colClues) {
        return solveBruteforce(rowClues, colClues);
    }

}
