package DSA2.Stack;

import java.util.Stack;

public class ValidParenthesis {
    public static void main(String[] args) {
        String A = "{([])}";
        System.out.println(checkValidParenthesis(A));
    }

    private static int checkValidParenthesis(String A){
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < A.length(); i++){
            if(A.charAt(i) == '{' || A.charAt(i) == '[' || A.charAt(i) == '(') {
                st.push(A.charAt(i));
            } else {
                if(st.isEmpty()) return 0;
                char ch = st.pop();
                if(ch == '(' && A.charAt(i) != ')'){
                    return 0;
                } else if (ch == '[' && A.charAt(i) != ']') {
                    return 0;
                } else if(ch == '{' && A.charAt(i) != '}'){
                    return 0;
                }
            }
        }

        return st.isEmpty() ? 1 : 0;
    }
}
