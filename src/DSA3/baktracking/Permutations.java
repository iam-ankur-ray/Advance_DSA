package DSA3.baktracking;

import java.util.ArrayList;

public class Permutations {
    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
        A.add(1);
        A.add(2);
        A.add(3);

        ArrayList<ArrayList<Integer>> answer = permute(A);
        System.out.println(answer);

    }

    /**
     * Print all the permutations
     * @param A array
     * @return list of array with all the permutations
     */
    public static ArrayList<ArrayList<Integer>> permute(ArrayList<Integer> A) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        boolean[] visited = new boolean[A.size()];

        backtrack(A, new ArrayList<>(), visited, result);

        return result;
    }



    /**
     * Helper method to write backtracking
     */
    public static void backtrack(ArrayList<Integer> A,
                          ArrayList<Integer> temp,
                          boolean[] visited,
                          ArrayList<ArrayList<Integer>> result) {

        if (temp.size() == A.size()) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < A.size(); i++) {

            if (visited[i]) {
                continue;
            }

            temp.add(A.get(i));
            visited[i] = true;

            backtrack(A, temp, visited, result);

            temp.remove(temp.size() - 1);
            visited[i] = false;
        }
    }
}
