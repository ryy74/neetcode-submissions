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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> indexes = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            indexes.put(inorder[i], i);
        }

        return build(preorder, inorder, indexes, 0, preorder.length - 1, 0, inorder.length - 1);
    }

    private TreeNode build(
        int[] preorder, 
        int[] inorder, 
        HashMap<Integer, Integer> indexes,
        int preLeft,
        int preRight,
        int inLeft,
        int inRight
    ) {
        if (preLeft > preRight) {
            return null;
        }

        int root = preorder[preLeft];
        int leftSize = indexes.get(root) - inLeft;

        TreeNode left = build(
            preorder,
            inorder,
            indexes,
            preLeft + 1,
            preLeft + leftSize,
            inLeft,
            indexes.get(root) - 1
        );
        TreeNode right = build(
            preorder,
            inorder,
            indexes,
            preLeft + leftSize + 1,
            preRight,
            indexes.get(root) + 1,
            inRight
        );

        return new TreeNode(root, left, right);
    }
}
