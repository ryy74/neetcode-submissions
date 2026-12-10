/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> tree = new ArrayList<>();
        inOrder(root, tree, k);

        return tree.get(k - 1);
    }

    private void inOrder(TreeNode root, List<Integer> curr, int k) {
        if (root == null || curr.size() >= k) {
            return;
        }

        inOrder(root.left, curr, k);

        if (curr.size() >= k) {
            return;
        }

        curr.add(root.val);

        inOrder(root.right, curr, k);
    }
}
