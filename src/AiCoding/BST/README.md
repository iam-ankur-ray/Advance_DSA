# BST Study Notes & Summary

A reference guide covering the files, implementations, bug fixes, optimizations, and key learnings from working through `src/AiCoding/BST`.

---

## 1. Files & How They Relate

| File | Role |
|---|---|
| `TreeNode.java` | Standalone data node (`public int val`, `TreeNode left`, `TreeNode right`, constructor). |
| `Tree.java` | Static BST utility methods operating on `TreeNode`: `contains`, `insert`, `inorderTraversal`, `isValidBST`, `kthSmallest`, `lowestCommonAncestor`. |
| `TestTree.java` | Assertion-based tests (`testExistingMethodsStillWork`, `testKthSmallest`, `testLowestCommonAncestor`) using the sample tree `{5, 3, 7, 2, 4, 6, 8}`. |
| `Stats.java` | Standalone array summary helper (`summarize(int[] arr)` -> `min`, `max`, `sum`). Does not interact with `Tree` or `TreeNode`. |

*(There is no `Main.java` in this folder.)*

---

## 2. Method Complexity Summary (`Tree.java`)

| Method | Time | Extra Space | Core BST Idea |
|---|---|---|---|
| `insert(root, val)` | $O(h)$ | $O(h)$ recursion | Left/right branching |
| `contains(root, val)` | $O(h)$ | $O(1)$ iterative | Left/right branching (discard opposite subtree) |
| `inorderTraversal(root)` | $O(n)$ | $O(n)$ output + $O(h)$ stack | `left -> node -> right` yields sorted order |
| `isValidBST(root)` | $O(n)$ | $O(h)$ recursion | Global ancestor bounds `(low, high)` |
| `kthSmallest(root, k)` | $O(h + k)$ | $O(h)$ stack | Inorder traversal stopped early |
| `lowestCommonAncestor(root, p, q)` | $O(h)$ | $O(1)$ iterative | Left/right branching to first split point |

*Note: $h$ is the tree height — $O(\log n)$ when balanced, $O(n)$ worst case when skewed (since `Tree.insert` does not self-balance).*

---

## 3. `Tree.insert` — Trace & Classic Bug

### Insertion Trace: `{5, 3, 7, 2, 4, 6, 8}`
Rule: `val < root.val` goes left; `val >= root.val` (including duplicates) goes right.

```text
        5
      /   \
     3     7
    / \   / \
   2   4 6   8
```

- Left child of `3`: **`2`**
- Right child of `7`: **`8`**

### Bug: Ignoring the Recursive Return Value
```java
// Buggy:
if (val < root.val) {
    insert(root.left, val);   // new node is discarded!
} else {
    insert(root.right, val);  // new node is discarded!
}

// Fixed:
if (val < root.val) {
    root.left = insert(root.left, val);
} else {
    root.right = insert(root.right, val);
}
```

**Why it fails:** Java passes object references **by value**. Passing `null` (`root.left`) into the recursive call lets the callee create and return `new TreeNode(val)`, but it cannot update the caller's field unless the return value is assigned back.

**Walkthrough — inserting `3` into `{5}`:**
- *Before fix:* `insert(5, 3)` calls `insert(null, 3)`, which returns `TreeNode(3)`. That return value is dropped, `5.left` remains `null`, and the tree stays stuck at `[5]`.
- *After fix:* `root.left = insert(null, 3)` attaches `5.left -> TreeNode(3)`, producing `[3, 5]`.

---

## 4. `Tree.inorderTraversal`

- Visits nodes in **`left -> node -> right`** order.
- On **any** valid BST (regardless of shape or insertion order), every value in `node.left` is smaller than `node.val` and every value in `node.right` is larger. By induction, the returned list is **guaranteed** to be sorted ascending (strictly increasing under `isValidBST`, non-decreasing if duplicates are inserted via `insert`).
- On an **empty tree (`root == null`)**, it returns an empty `List<Integer>` (`[]`), **not** `null`.

---

## 5. `Tree.isValidBST` — Global Bounds vs. Immediate Parent

### Why Both `low` and `high` Are Needed
Checking only immediate children/parents forgets constraints from higher ancestors. Passing `(low, high)` down preserves the tightest valid range imposed by **all** ancestors along the path:
- Descending **left** tightens `high` to `node.val`.
- Descending **right** tightens `low` to `node.val`.
- Bounds start at `Long.MIN_VALUE` and `Long.MAX_VALUE` so `Integer.MIN_VALUE` and `Integer.MAX_VALUE` remain valid node values.

### Counterexample Tree That Exposes the Bug
```text
      5
     / \
    3   7
     \
      6
```
- **Immediate-child check (wrong -> `true`):** `3 < 5`, `7 > 5`, and `6 > 3` all pass locally.
- **`(low, high)` check (correct -> `false`):**
  - At `5`: range is `(-∞, +∞)`.
  - Left to `3`: range becomes `(-∞, 5)`.
  - Right to `6`: range becomes `(3, 5)`. Since `6 >= 5`, it fails `node.val >= high` and returns `false`.
- Inorder traversal is `[3, 6, 5, 7]` (unsorted).

### Strict (`<=`, `>=`) vs. Non-Strict (`<`, `>`)
- Currently `isValidBST` rejects `node.val <= low || node.val >= high` (open interval `(low, high)`): **no duplicates allowed anywhere**.
- Changing to `node.val < low || node.val > high` (closed interval `[low, high]`) would:
  - Allow **duplicates on either side** (left or right), making `inorderTraversal` non-decreasing rather than strictly increasing.
  - Accept trees `Tree.insert` could never produce (e.g., `5` with left child `5`).
- To allow duplicates **only in right subtrees** (matching `Tree.insert`), use asymmetric checks: `node.val < low || node.val >= high` (enforces `left < node <= right`).

---

## 6. `Tree.kthSmallest`

- **Builds on:** the sorted-order property of `inorderTraversal`.
- **Implementation:** iterative inorder using `Deque<TreeNode>` (`ArrayDeque`) that returns immediately when `--k == 0`.
- **Why early stopping matters:**
  - Building the full sorted list always takes $O(n)$ time and $O(n)$ space.
  - Stopping early takes **$O(h + k)$ time and $O(h)$ space** — right subtrees past the `k`-th node are never visited (e.g., on `{5, 3, 7, 2, 4, 6, 8}` with `k = 2`, nodes `4, 7, 6, 8` are never touched).
- **Edge cases:** returns `-1` if `root == null`, `k <= 0`, or `k` exceeds the number of nodes.

### Trace on `{5, 3, 7, 2, 4, 6, 8}` for `k = 3`
1. Push left spine: stack = `[2, 3, 5]` (top = `2`).
2. Pop `2`, `--k` -> `2`, `curr = 2.right` (`null`).
3. Pop `3`, `--k` -> `1`, `curr = 3.right` (`4`).
4. Push `4`: stack = `[4, 5]`.
5. Pop `4`, `--k` -> `0` -> **returns `4`**.

### Subtle Bug Caught During Testing
```java
// Buggy (missing '!'):
while (curr != null || stack.isEmpty()) {

// Fixed:
while (curr != null || !stack.isEmpty()) {
```
With the missing `!`, `k = 1` still passed (returned on iteration 1 before re-checking the loop condition), while `k = 3` exited early after popping `2` because `curr == null` and `stack.isEmpty()` was `false`, returning `-1`. (Also, if `k > size`, once the stack emptied it would re-enter and throw `NoSuchElementException`.)

---

## 7. `Tree.lowestCommonAncestor`

- **Builds on:** the left/right branching decision in `insert`.
- **Implementation:** iterative single-path walk starting at `curr = root`:
  - `p < curr.val && q < curr.val` -> go **left** (`curr = curr.left`).
  - `p > curr.val && q > curr.val` -> go **right** (`curr = curr.right`).
  - Otherwise (`curr.val` is between `p` and `q`, or equals `p`/`q`) -> **stop** and return `curr.val`.
- **Why no backtracking is needed:** In a BST (assuming distinct values and both targets exist), if both targets are strictly smaller than `curr.val`, neither can exist in `curr.right`, so discarding `curr.right` is final (and symmetrically for `>`). At the split point, stepping either way loses one target; if `curr.val` equals `p` or `q`, stepping deeper leaves `curr` behind.
- **Handles all orderings:** works for `p < q`, `p > q`, ancestor-descendant pairs, and `p == q`. Returns `-1` if `root == null`.
- **Complexity:** **$O(h)$ time, $O(1)$ space** (vs. $O(n)$ traversal on a plain binary tree).

---

## 8. `Tree.contains` — Optimization from $O(n)$ to $O(h)$

### Before (Brute Force)
Recursed into both subtrees (`contains(root.left, val) || contains(root.right, val)`), ignoring the BST invariant:
- Time: **$O(n)$** even on a balanced tree.
- Space: **$O(h)$** recursion stack.

### After (BST Walk, Iterative)
Compares `val` to `curr.val` and steps into only one subtree (`val < curr.val ? curr.left : curr.right`):
- Time: **$O(h)$** ($O(\log n)$ balanced, $O(n)$ skewed).
- Space: **$O(1)$**.

### Why It Matters at Scale (1,000 Lookups on 40,000 Nodes)
Assuming a balanced tree ($h \approx \log_2(40{,}000) \approx 16$):

| Metric | Before ($O(n)$) | After ($O(h)$) |
|---|---|---|
| Per lookup (worst case) | Up to $40{,}000$ visits | $\approx 16$ comparisons |
| 1,000 lookups total | Up to **$40{,}000{,}000$** recursive calls | $\approx$ **$16{,}000$** loop iterations |
| Extra space | $O(h)$ call stack | $O(1)$ |

**~2,500× fewer node visits.**

*Caveat:* If 40,000 values are inserted in sorted order into an unbalanced BST, $h$ degrades to $40{,}000$ ($O(n)$ time), though the iterative implementation still avoids the `StackOverflowError` that recursion can hit at that depth.

---

## 9. Running Tests

From the `src/AiCoding` directory, compile and run `BST.TestTree` with assertions enabled (`-ea`):

```powershell
javac -d out BST\TreeNode.java BST\Tree.java BST\TestTree.java
java -ea -cp out BST.TestTree
```

Expected output:
```text
PASS: testExistingMethodsStillWork
PASS: testKthSmallest
PASS: testLowestCommonAncestor
All tests passed!
```
