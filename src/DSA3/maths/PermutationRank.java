package DSA3.maths;

public class PermutationRank {

    public static void main(String[] args) {
        System.out.println(rank("cba"));
    }

    public static int rank(String str){
        int ans = 0;
        int[] factorials = fatorial(str.length());
        for(int i = 0; i < str.length(); i++){
            int count = 0;

            for(int j = i + 1; j < str.length(); j++){
                if(str.charAt(i) > str.charAt(j)){
                    count++;
                }
            }

            ans += count * (factorials[str.length() - i - 1]);
        }

        return ans + 1;
    }

    public static int[] fatorial(int n){
        int[] factorial = new int[n];

        factorial[0] = 1;

        for(int i = 1; i < n; i++){
            factorial[i] = factorial[i-1] * i;
        }

        return factorial;
    }
}
