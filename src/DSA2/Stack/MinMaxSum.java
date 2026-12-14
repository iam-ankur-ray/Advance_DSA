package DSA2.Stack;

import java.util.Stack;

public class MinMaxSum {

    public static void main(String[] args) {
        int[] A = { 4, 7, 3, 8 };
        System.out.println(minMaxSumOfSubArrays(A));
    }

    /**
     * Find minimum and maximum element in the sub-array and return the sum of all
     * those values
     */

    private static int minMaxSumOfSubArrays(int[] A) {
        final int MODE = 1000000007;
        int size = A.length;
        if (size == 1) {
            return 0;
        }

        int[] smallerLeft = nearestSmallerFromLeft(A);
        int[] smallerRight = nearestSmallerFromRight(A);
        int[] greaterLeft = nearestGreaterFromLeft(A);
        int[] greaterRight = nearestGreaterFromRight(A);

        long ans = 0;

        for (int i = 0; i < size; i++) {
            long maxCount = (long) (i - greaterLeft[i]) * (greaterRight[i] - i);
            long minCount = (long) (i - smallerLeft[i]) * (smallerRight[i] - i);
            long diff = (maxCount - minCount) % MODE;
            long contrib = ((long) (A[i] % MODE) * diff) % MODE;
            ans = (ans + contrib) % MODE;
        }

        return (int) ((ans + MODE) % MODE);

    }

    /**
     * Method to extract the nearest smaller from left
     */

    private static int[] nearestSmallerFromLeft(int[] A) {
        int size = A.length;
        int[] result = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < size; i++) {

            while (!st.isEmpty() && A[st.peek()] >= A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = st.peek();
            }

            st.push(i);
        }

        return result;

    }

    /**
     * Method to extract the nearest greater from left
     */

    private static int[] nearestGreaterFromLeft(int[] A) {
        int size = A.length;
        int[] result = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < size; i++) {

            while (!st.isEmpty() && A[st.peek()] <= A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = st.peek();
            }

            st.push(i);
        }

        return result;

    }

    /**
     * Method to extract the nearest smaller from right
     */

    private static int[] nearestSmallerFromRight(int[] A) {
        int size = A.length;
        int[] result = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = size - 1; i >= 0; i--) {

            while (!st.isEmpty() && A[st.peek()] > A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                result[i] = size;
            } else {
                result[i] = st.peek();
            }

            st.push(i);
        }

        return result;

    }

    /**
     * Method to extract the nearest greater from right
     */

    private static int[] nearestGreaterFromRight(int[] A) {
        int size = A.length;
        int[] result = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = size - 1; i >= 0; i--) {

            while (!st.isEmpty() && A[st.peek()] < A[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                result[i] = size;
            } else {
                result[i] = st.peek();
            }

            st.push(i);
        }

        return result;

    }

}
