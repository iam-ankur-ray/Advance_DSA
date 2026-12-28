import java.util.*;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] ans = unsorted(new int[]{4,2,6,3,9},5);
        for(int i : ans){
            System.out.print(i + " ");
        }
    }


    private static int[] sorted(int[] A, int B) {
       int i = 0, j = A.length-1;
       int[] ans = new int[2];
       while(i < j){
           int sum = A[i] + A[j];
           if(sum > B){
               j--;
           } else if(sum < B){
               i++;
           } else {
               ans[0] = i + 1;
               ans[1] = j + 1;
               return ans;
           }
       }

       return new int[]{-1,-1};
    }

    private static int[] unsorted(int[] A, int B){
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i = 0; i < A.length; i++){
            if(hm.containsKey(B - A[i])){
                return new int[]{i,hm.get(B-A[i])};
            } else {
                hm.put(A[i],i);
            }
        }

        return new int[]{-1,-1};
    }


}
