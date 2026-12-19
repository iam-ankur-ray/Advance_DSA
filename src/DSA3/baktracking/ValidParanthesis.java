package DSA3.baktracking;

import java.util.ArrayList;
import java.util.Scanner;

public class ValidParanthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        ArrayList<String> paranthesis = generateParenthesis(A);
        System.out.println(paranthesis);
    }

    private static ArrayList<String> generateParenthesis(int A){
        ArrayList<String> answer = new ArrayList<>();
        helper(answer, A, "", 0, 0);
        return answer;
    }


    private static void helper(ArrayList<String> answer, int A, String current, int open, int close){
        if(open == A && close == A){
            answer.add(current);
            return;
        }

        if(open < A){
            helper(answer, A, current + "(", open+1, close);
        }

        if(close < open){
            helper(answer,A,current + ")", open, close+1);
        }

    }
}
