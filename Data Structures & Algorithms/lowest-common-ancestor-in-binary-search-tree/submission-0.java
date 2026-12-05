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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
          int parentValue = root.val;
        int pVal = p.val;
        int qValue = q.val;
        if (pVal > parentValue && qValue > parentValue) {
            return lowestCommonAncestor(root.right, p, q);
        }
        if (pVal < parentValue && qValue < parentValue) {
            return lowestCommonAncestor(root.left, p, q);
        }
        return root;
    }
}
