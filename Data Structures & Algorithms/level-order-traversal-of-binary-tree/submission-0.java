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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        List<List<Integer>> result = new ArrayList<>();

        if (root != null) {
            q.offer(root);
        }

        while (!q.isEmpty()) {
            List<Integer> layer = new ArrayList<>();

            int size = q.size();

            for (int i = 0; i < size; i++) {
                layer.add(q.peek().val);
                TreeNode curr = q.poll();

                if (curr.left != null) {
                    q.add(curr.left);
                }

                if (curr.right != null) {
                    q.add(curr.right);
                }
            }

            result.add(layer);
        }

        return result;
    }
}
