package BST;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Tree {

    /**
     * Return true if val exists in the BST rooted at root.
     * Uses the BST ordering property for O(h) time and O(1) extra space.
     */
    public static boolean contains(TreeNode root, int val) {
        TreeNode curr = root;
        while (curr != null) {
            if (val == curr.val) {
                return true;
            }
            curr = val < curr.val ? curr.left : curr.right;
        }
        return false;
    }

    /**
     * Insert val into the BST rooted at root and return the (possibly
     * new) root. Duplicate values are inserted into the right subtree.
     */
    public static TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    /** Return the values of the tree in sorted (inorder) order. */
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private static void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorderHelper(node.left, result);
        result.add(node.val);
        inorderHelper(node.right, result);
    }

    /**
     * Return true if the tree rooted at root is a valid binary search
     * tree: every node's value must fall strictly within the bounds
     * established by all of its ancestors, not just its immediate
     * parent.
     */
    public static boolean isValidBST(TreeNode root) {
        return isValidBSTHelper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isValidBSTHelper(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.val <= low || node.val >= high) {
            return false;
        }
        return isValidBSTHelper(node.left, low, node.val)
                && isValidBSTHelper(node.right, node.val, high);
    }

    /**
     * Return the kth smallest value in the BST (1-indexed: k=1 is the
     * smallest). Stops the inorder traversal early for O(h + k) time.
     * Returns -1 if root is null, k <= 0, or k exceeds the tree size.
     */
    public static int kthSmallest(TreeNode root, int k) {
        if (root == null || k <= 0) {
            return -1;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if (--k == 0) {
                return curr.val;
            }
            curr = curr.right;
        }
        return -1;
    }

    /**
     * Return the value of the lowest common ancestor of the nodes with
     * values p and q in the BST. Assumes both p and q exist in the tree.
     * Uses the BST ordering property to walk a single root-to-split
     * path in O(h) time and O(1) extra space. Returns -1 if root is null.
     */
    public static int lowestCommonAncestor(TreeNode root, int p, int q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p < curr.val && q < curr.val) {
                curr = curr.left;
            } else if (p > curr.val && q > curr.val) {
                curr = curr.right;
            } else {
                return curr.val;
            }
        }
        return -1;
    }
}
