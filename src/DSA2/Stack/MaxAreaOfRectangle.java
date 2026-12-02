package DSA2.Stack;

import java.util.Stack;

public class MaxAreaOfRectangle {
    public static void main(String[] args) {
        int[] A = {1,2,3,2,1};
        //System.out.println(bruteForce(A));
        System.out.println(getMaxArea(A));
    }

    private static int bruteForce(int[] A){
        int ans = 0;
        int height = 0, width = 0;

        for(int i = 0; i < A.length; i++){
            height = A[i];
            for(int j = i; j < A.length; j++){
                height = Math.min(height,A[j]);
                width = j - i + 1;
                ans = Math.max(ans, (height * width));
            }
        }

        return ans;
    }

    private static int getMaxArea(int[] A){
        if (A == null || A.length == 0) {
            return 0;
        }
        int ans = 0;
        int size = A.length;
        int[] left = new int[size];

        Stack<Integer> stl = new Stack<>();
        for(int i = 0; i < size; i++){
            while (!stl.isEmpty() && A[stl.peek()] >= A[i]){
                stl.pop();
            }

            if(stl.isEmpty()){
                left[i] = -1;
            } else {
                left[i] = stl.peek();
            }

            stl.push(i);
        }

        int[] right = new int[size];
        Stack<Integer> str = new Stack<>();
        for(int i = size - 1; i >= 0; i--){
            while(!str.isEmpty() && A[str.peek()] >= A[i]){
                str.pop();
            }

            if(str.isEmpty()){
                right[i] = size;
            } else {
                right[i] = str.peek();
            }

            str.push(i);
        }

        for(int i = 0; i < size; i++){
            int j = left[i];
            int k = right[i];

            ans = Math.max(ans, (k - j - 1) * A[i]);
        }

        return ans;
    }

}
