package DSA2.Stack;

import java.util.Stack;

public class NearestSmallerElement {

    public static void main(String[] args) {
        int[] A = { 34, 35, 27, 42, 5, 28, 39, 20, 28 };
        int[] ans = nearestSmallerFromLeft(A);
        int[] greater = nearestGreaterFromLeft(A);

        for (int i : greater) {
            System.out.print(i + " ");
        }
    }

    /**
     * Method to create an array of elements either with -1 or the value of nearest
     * smaller element
     */

    private static int[] nearestSmallerFromLeft(int[] A) {
        int size = A.length;
        int[] ans = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < size; i++) {
            while (!st.isEmpty() && A[st.peek()] >= A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = A[st.peek()];
            }

            st.push(i);
        }

        return ans;
    }

    private static int[] nearestGreaterFromLeft(int[] A) {
        Stack<Integer> st = new Stack<>();
        int size = A.length;
        int ans[] = new int[size];

        for (int i = 0; i < size; i++) {
            while (!st.isEmpty() && A[st.peek()] <= A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = A[st.peek()];
            }

            st.push(i);
        }

        return ans;
    }
}
