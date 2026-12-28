package DSA3.BinaryTrees;


public class SortedArrayToTree {
    public static void main(String[] args) {
        int[] A = {1, 2, 3, 5, 10};
        System.out.println(sortedArrayToBST(A));
    }

    public static TreeNode sortedArrayToBST(final int[] A){
        int mid = A.length/2;
        TreeNode head = new TreeNode(A[mid]);

        for(int i = 0; i < mid; i++){

        }
        return new TreeNode(4);
    }
}


class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) {
       val = x;
       left=null;
       right=null;
      }
  }