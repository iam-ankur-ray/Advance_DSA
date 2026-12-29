package AiCoding;

public class Main {
    public static void main(String[] args) {
        int[][] rowClues = { { 2 }, { 1, 1 }, { 5 }, { 1, 1 }, { 2 } };
        int[][] colClues = { { 2 }, { 1, 1 }, { 5 }, { 1, 1 }, { 2 } };

        System.out.println("Solving 5x5 nonogram...");
        int[][] solution = Solver.solve(rowClues, colClues);
        if (solution != null) {
            System.out.println("Solution found:");
            Grid.printGrid(solution);
        } else {
            System.out.println("No solution found.");
        }
    }
}
