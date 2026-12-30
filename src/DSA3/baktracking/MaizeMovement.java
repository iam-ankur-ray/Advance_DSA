package DSA3.baktracking;

import java.util.ArrayList;

public class MaizeMovement {
    static int M;
    static int N;
    static int minDistance;

    public static int FindShortestPath(int[][] A, int B, int C, int D, int E) {
        if(A[B][C] == 0 || A[D][E] == 0){
            return -1;
        }
        M = A.length;
        N = A[0].length;

        boolean[][] visited = new boolean[M][N];
        minDistance = Integer.MAX_VALUE;

        helperShortestPath(A,B,C,D,E,visited,0);
        return minDistance == Integer.MAX_VALUE ? -1 : minDistance;
    }

    public static void helperShortestPath(int[][] A, int i, int j, int D, int E, boolean[][] visited,int steps){

        //Base case
        if(i==D && j == E){
            minDistance = Math.min(minDistance, steps);
            return;
        }

        visited[i][j] = true;

        // Move up
        if(i - 1 >= 0 && A[i-1][j] == 1 && !visited[i-1][j]){
            helperShortestPath(A,i-1,j, D, E, visited, steps+1);
        }

        //Move down
        if(i + 1 < M && A[i+1][j] == 1 && !visited[i+1][j]){
            helperShortestPath(A,i+1,j, D, E, visited, steps+1);
        }

        //Move left
        if(j-1 >= 0 && A[i][j-1]==1 && !visited[i][j-1]){
            helperShortestPath(A,i,j-1,D,E,visited,steps+1);
        }

        //Move right
        if(j+1 < N && A[i][j+1]==1 && !visited[i][j+1]){
            helperShortestPath(A,i,j+1,D,E,visited,steps+1);
        }

        visited[i][j] = false;
    }

    private static ArrayList<String> printAllPaths(int i, int j, int A , int B, ArrayList<String> ans, String current){
        if(i == A -1 && j == B-1){
            ans.add(current);
            return ans;
        }

        if(i < A - 1){
            current += 'D';
            printAllPaths(i + 1, j, A, B, ans, current);
            current = current.substring(0, current.length()-1);
        }

        if(j < B-1){
            current += 'R';
            printAllPaths(i, j+1,A, B, ans, current);
            current = current.substring(0, current.length()-1);
        }

        return ans;
    }

    public static void main(String[] args) {
        String current = "";
        ArrayList<String> ans = new ArrayList<>();
        ans = printAllPaths(0,0,1,2, ans, current);
        System.out.println(ans);
    }

}
