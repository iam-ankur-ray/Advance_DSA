package DSA3.baktracking;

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

}
