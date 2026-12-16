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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) {
            return "#";
        }

        StringBuilder result = new StringBuilder();

        Queue<TreeNode> q = new ArrayDeque<>();

        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (curr.val == -1001) {
                result.append("#|");
                continue;
            } else {
                result.append(curr.val ).append("|");
            }

            if (curr.left != null) {
                q.offer(curr.left);
            } else {
                q.offer(new TreeNode(-1001));
            }

            if (curr.right != null) {
                q.offer(curr.right);
            } else {
                q.offer(new TreeNode(-1001));
            }
        }

        return result.substring(0, result.length() - 1);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.equals("#")) return null;

        String[] tokens = data.split("\\|");

        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        int index = 1;

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (!tokens[index].equals("#")) {
                curr.left = new TreeNode(Integer.parseInt(tokens[index]));
                q.offer(curr.left);
            }
            index++;

            if (!tokens[index].equals("#")) {
                curr.right = new TreeNode(Integer.parseInt(tokens[index]));
                q.offer(curr.right);
            }
            index++;
        }

        return root;
    }
}
