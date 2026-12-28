package DSA3.maths;

public class PairWithGivenSum {

    public static void main(String[] args) {
        int[] A = {-4,1, 5, 7, 10,12};
        System.out.println(findPairsWithSum(A,8));
    }


    /**
     * Given a sorted array of integers (not necessarily distinct) A and an integer B,
     * find and return how many pair of integers ( A[i], A[j] ) such that i != j have sum equal to B.
     *
     * Since the number of such pairs can be very large, return number of such pairs modulo (10^9 + 7).
     */

    private static int findPairsWithSum(int[] A, int B){
        int i = 0, j = A.length - 1, count = 0;

        while(i != j){
            int sum = A[i] + A[j];
            if(sum == B){
                count++;
                j--;
            } else if(sum > B){
                j--;
            } else {
                i++;
            }
        }

        return count;

    }

    //With duplicate values\\
    private static int findDuplicatepairs(int[] A, int B){
        final long MOD = 1_000_000_007L;
        int i = 0;
        int j = A.length - 1;
        long count = 0;

        while (i < j) {
            long sum = (long) A[i] + A[j];

            if (sum < B) {
                i++;
            } else if (sum > B) {
                j--;
            } else if (A[i] == A[j]) {
                // Every value from i through j is the same.
                // Choose any two different indices.
                long length = j - i + 1L;
                count += length * (length - 1) / 2;
                break;
            } else {
                // Count matching copies on both ends.
                int leftValue = A[i];
                int rightValue = A[j];
                long leftCount = 0;
                long rightCount = 0;

                while (i <= j && A[i] == leftValue) {
                    leftCount++;
                    i++;
                }

                while (j >= i && A[j] == rightValue) {
                    rightCount++;
                    j--;
                }

                count += leftCount * rightCount;
                count %= MOD;
            }
        }

        return (int) (count % MOD);
    }
}
