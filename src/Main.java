import java.util.*;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int number = sc.nextInt();
        helper(number,1);
    }


    private static void helper(int A, int current) {
        // Base case
        if(current > A){
            return;
        }

        // Recursive call
        helper(A, current + 1);

        // Print current stars
        for(int i = 1; i <= current; i++){
            System.out.print("* ");
        }
        // Move to next line
        System.out.println();
    }
}
