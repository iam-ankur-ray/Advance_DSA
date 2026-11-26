package DSA2.Stack;

import java.util.Stack;

public class NearestSmallerElement {

    public static void main(String[] args) {
        int[] A = {34,35,27,42,5,28,39,20,28};
        int[] ans = nearestSmaller(A);
        for(int i : ans){
            System.out.print(i + " ");
        }
    }

    /**
     * Method to create an array of elements either with -1 or the index of nearest smaller element
     */

    private static int[] nearestSmaller(int[] A){
        int size = A.length;
        int[] ans = new int[size];

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < size; i++){
            while (!st.isEmpty() && A[st.peek()] >= A[i]){
                st.pop();
            }

            if(st.isEmpty()){
                ans[i] = -1;
            } else {
                ans[i] = A[st.peek()];
            }

            st.push(i);
        }

        return ans;
    }
}
