package DSA3.maths;

import java.util.Arrays;

public class PascalTriangle {
    public static void main(String[] args) {
        int[][] ans = getValuesOfPascal(5);

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] getValuesOfPascal(int A){
        int[][] ans = new int[A][A];

        for(int i = 0; i < A; i++){
            ans[i][0] = 1;
            ans[i][i] = 1;

            for(int j = 1; j < i; j++){
                ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }
        }

        return ans;
    }
}
