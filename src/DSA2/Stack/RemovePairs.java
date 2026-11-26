package DSA2.Stack;

import java.util.Stack;

public class RemovePairs {
    public static void main(String[] args) {
        String str = "abbacx";
        System.out.println(removePairs(str));
    }

    private static String removePairs(String str){
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            if(!st.isEmpty() && str.charAt(i) == st.peek()){
                st.pop();
            } else {
                st.push(str.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder();
        for(char c : st){
            sb.append(c);
        }

        return sb.toString();
    }
}
