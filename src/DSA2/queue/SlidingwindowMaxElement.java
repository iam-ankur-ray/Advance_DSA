package DSA2.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingwindowMaxElement {
    public static void main(String[] args) {
        int[] A = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int[] answer = getMaxFromWindow(A, 10);
        for (int i : answer) {
            System.out.print(i + " ");
        }
    }

    private static int[] getMaxFromWindow(int[] A, int B) {
        int size = A.length;

        if (B > size) {
            int max = A[0];
            for (int i : A) {
                if (i > max) {
                    max = i;
                }
            }

            return new int[] { max };
        }

        Deque<Integer> stalls = new ArrayDeque<>();
        int[] result = new int[size - B + 1];

        for (int i = 0; i < size; i++) {
            // check if window has element and within window size
            while (!stalls.isEmpty() && stalls.peekFirst() <= i - B) {
                stalls.pollFirst();
            }

            // current element value makes smaller candidates unnecessary
            while (!stalls.isEmpty() && A[stalls.peekLast()] <= A[i]) {
                stalls.pollLast();
            }

            stalls.offerLast(i);

            if (i >= B - 1) {
                if (!stalls.isEmpty()) {
                    result[i - B + 1] = A[stalls.peekFirst()];
                }
            }
        }

        return result;
    }
}
