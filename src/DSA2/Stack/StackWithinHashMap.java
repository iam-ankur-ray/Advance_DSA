package DSA2.Stack;

import java.util.*;

public class StackWithinHashMap {

    public int[] solve(int[][] A) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Stack<Integer>> group = new HashMap<>();

        int maxFreq = 0;
        int[] ans = new int[A.length];

        for (int i = 0; i < A.length; i++) {

            int type = A[i][0];
            int val = A[i][1];

            if (type == 1) {

                int currentFrequency = freq.getOrDefault(val, 0) + 1;
                freq.put(val, currentFrequency);

                maxFreq = Math.max(maxFreq, currentFrequency);

                if (!group.containsKey(currentFrequency)) {
                    group.put(currentFrequency, new Stack<>());
                }

                group.get(currentFrequency).push(val);
                ans[i] = -1;

            } else {

                int element = group.get(maxFreq).pop();

                ans[i] = element;

                freq.put(element, freq.get(element) - 1);

                if (group.get(maxFreq).isEmpty()) {
                    maxFreq--;
                }
            }
        }

        return ans;
    }
}