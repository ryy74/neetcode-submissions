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

    record Entry(TreeNode node, Integer max) {}

    public int goodNodes(TreeNode root) {
        Queue<Entry> q = new ArrayDeque<>();

        q.offer(new Entry(root, -101));

        int result = 0;

        while (!q.isEmpty()) {
            Entry e = q.poll();
            if (e.node().val >= e.max()) {
                result++;
            }

            int newMax = Math.max(e.node().val, e.max());

            if (e.node().left != null) {
                q.offer(new Entry(e.node().left, newMax));
            }

            if (e.node().right != null) {
                q.offer(new Entry(e.node().right, newMax));
            }
        }

        return result;
    }
}
