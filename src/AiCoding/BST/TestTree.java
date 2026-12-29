package BST;

public class TestTree {
    public static void main(String[] args) {
        testExistingMethodsStillWork();
        testKthSmallest();
        testLowestCommonAncestor();
        System.out.println("All tests passed!");
    }

    private static TreeNode buildSampleTree() {
        TreeNode root = null;
        for (int v : new int[] { 5, 3, 7, 2, 4, 6, 8 }) {
            root = Tree.insert(root, v);
        }
        return root;
    }

    public static void testExistingMethodsStillWork() {
        TreeNode root = buildSampleTree();
        assert Tree.inorderTraversal(root).equals(java.util.List.of(2, 3, 4, 5, 6, 7, 8))
                : "inorderTraversal should still work correctly";
        System.out.println("PASS: testExistingMethodsStillWork");
    }

    public static void testKthSmallest() {
        TreeNode root = buildSampleTree();
        assert Tree.kthSmallest(root, 1) == 2 : "1st smallest should be 2";
        assert Tree.kthSmallest(root, 3) == 4 : "3rd smallest should be 4";
        assert Tree.kthSmallest(root, 7) == 8 : "7th smallest should be 8";
        System.out.println("PASS: testKthSmallest");
    }

    public static void testLowestCommonAncestor() {
        TreeNode root = buildSampleTree();
        assert Tree.lowestCommonAncestor(root, 2, 4) == 3
                : "LCA of 2 and 4 should be 3";
        assert Tree.lowestCommonAncestor(root, 6, 8) == 7
                : "LCA of 6 and 8 should be 7";
        assert Tree.lowestCommonAncestor(root, 2, 8) == 5
                : "LCA of 2 and 8 should be 5";
        System.out.println("PASS: testLowestCommonAncestor");
    }
}
