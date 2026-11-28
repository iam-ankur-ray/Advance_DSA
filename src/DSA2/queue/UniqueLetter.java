package DSA2.queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;

public class UniqueLetter {
    public static void main(String[] args) {
        System.out.println(getUniqueLetters("ababc")); // Expected: aab#c
        System.out.println(getUniqueLetters("aabcd")); // Expected: a#bbb
    }

    public static String getUniqueLetters(String A) {
        A = A.toLowerCase();

        HashMap<Character, Integer> hm = new HashMap<>();
        Deque<Character> letters = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < A.length(); i++) {
            char c = A.charAt(i);
            int freq = hm.getOrDefault(c, 0) + 1;
            hm.put(c, freq);

            // Only enqueue when seen for the first time
            if (freq == 1) {
                letters.offerLast(c);
            }

            // Discard repeated characters from the front of the queue
            while (!letters.isEmpty() && hm.get(letters.peekFirst()) > 1) {
                letters.pollFirst();
            }

            if (letters.isEmpty()) {
                result.append('#');
            } else {
                result.append(letters.peekFirst());
            }
        }

        return result.toString();
    }
}
