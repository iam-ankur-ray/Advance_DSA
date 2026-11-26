import java.util.*;

public class Solution {
    public static void main(String[] args) {
        String brackets = "{[()]}";
        System.out.println("Brackets: " + brackets);
        System.out.println("Is valid: " + Parser.isValidParentheses(brackets));

        String withDupes = "abbaca";
        System.out.println("With duplicates: " + withDupes);
        System.out.println("After removing adjacent duplicates: "
                + Parser.removeAdjacentDuplicates(withDupes));

        String encoded = "3[a2[c]]";
        System.out.println("Encoded: " + encoded);
        System.out.println("Decoded: " + Parser.decodeString(encoded));

        int[] lengths = {brackets.length(), withDupes.length(), encoded.length()};
        System.out.println("Input length stats: " + Stats.summarize(lengths));
    }

class Parser {
        /** Return true if s consists of correctly matched and nested
         *  brackets: (), [], and {}. */
        public static boolean isValidParentheses(String s) {
            Map<Character, Character> pairs = new HashMap<>();
            pairs.put(')', '(');
            pairs.put(']', '[');
            pairs.put('}', '{');

            Deque<Character> stack = new ArrayDeque<>();
            for (char c : s.toCharArray()) {
                if (c == '(' || c == '[' || c == '{') {
                    stack.push(c);
                } else if (pairs.containsKey(c)) {
                    if (stack.isEmpty() || !stack.peek().equals(pairs.get(c))) {
                        return false;
                    }
                    stack.pop();
                }
            }
            return stack.isEmpty();
        }

        /** Repeatedly remove adjacent pairs of identical characters until
         *  none remain, using a single-pass stack. */
    public static String removeAdjacentDuplicates(String s) {
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i < s.length() - 1; i++) {
                if (s.charAt(i) == s.charAt(i + 1)) {
                    s = s.substring(0, i) + s.substring(i + 2);
                    changed = true;
                    break;
                }
            }
        }
        return s;
    }

        /** Decode a run-length-encoded string like "3[a2[c]]" into "accaccacc".
         *  Uses a stack to handle nested bracket groups. */
        public static String decodeString(String s) {
            Deque<String> stringStack = new ArrayDeque<>();
            Deque<Integer> countStack = new ArrayDeque<>();
            StringBuilder current = new StringBuilder();
            int num = 0;

            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                } else if (c == '[') {
                    stringStack.push(current.toString());
                    countStack.push(num);
                    current = new StringBuilder();
                    num = 0;
                } else if (c == ']') {
                    StringBuilder prev = new StringBuilder(stringStack.pop());
                    int count = countStack.pop();
                    for (int i = 0; i < count; i++) {
                        prev.append(current);
                    }
                    current = prev;
                } else {
                    current.append(c);
                }
            }
            return current.toString();
        }

        /** Simplify a Unix-style absolute path: collapse "." (current
         *  directory), resolve ".." (parent directory) against a stack of
         *  path segments, and collapse repeated slashes. The result should
         *  always start with "/" and never end with a trailing "/" unless
         *  it is the root "/". */
        public static String simplifyPath(String path) {
            Deque<String> stack = new ArrayDeque<>();

            for (String segment : path.split("/")) {
                if (segment.isEmpty() || segment.equals(".")) {
                    continue;
                }
                if (segment.equals("..")) {
                    if (!stack.isEmpty()) {
                        stack.pop();
                    }
                } else {
                    stack.push(segment);
                }
            }

            if (stack.isEmpty()) {
                return "/";
            }

            StringBuilder result = new StringBuilder();
            while (!stack.isEmpty()) {
                result.append("/").append(stack.pollLast());
            }
            return result.toString();
        }

        /** Evaluate a simple arithmetic expression containing non-negative
         *  integers, '+', '-', parentheses, and spaces (no '*' or '/').
         *  E.g. "(1+(4+5+2)-3)+(6+8)" -> 23. Use a stack to handle nested
         *  parentheses. */
        public static int basicCalculator(String s) {
            Deque<Integer> stack = new ArrayDeque<>();
            int result = 0;
            int number = 0;
            int sign = 1;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    number = number * 10 + (c - '0');
                } else if (c == '+') {
                    result += sign * number;
                    number = 0;
                    sign = 1;
                } else if (c == '-') {
                    result += sign * number;
                    number = 0;
                    sign = -1;
                } else if (c == '(') {
                    stack.push(result);
                    stack.push(sign);
                    result = 0;
                    sign = 1;
                } else if (c == ')') {
                    result += sign * number;
                    number = 0;
                    result = stack.pop() * result;
                    result += stack.pop();
                    sign = 1;
                }
            }

            return result + sign * number;
        }
    }
}

class Stats {
    /** Return a summary map with min, max, and sum of the array. */
    public static Map<String, Integer> summarize(int[] arr) {
        Map<String, Integer> summary = new HashMap<>();
        if (arr.length == 0) {
            summary.put("min", 0);
            summary.put("max", 0);
            summary.put("sum", 0);
            return summary;
        }
        int min = arr[0];
        int max = arr[0];
        int sum = 0;
        for (int val : arr) {
            min = Math.min(min, val);
            max = Math.max(max, val);
            sum += val;
        }
        summary.put("min", min);
        summary.put("max", max);
        summary.put("sum", sum);
        return summary;
    }
}
