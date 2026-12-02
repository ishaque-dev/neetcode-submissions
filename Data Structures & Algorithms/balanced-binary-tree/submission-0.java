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
    int result=0;
      private int getHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftLength = getHeight(root.left);
        int rightLength = getHeight(root.right);
        result = Math.max(result, leftLength + rightLength);
        return 1 + Math.max(leftLength, rightLength);
    }
    public boolean isBalanced(TreeNode root) {
         if (root == null) {
            return true;
        }
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);
        int balanceFactor = Math.abs(rightHeight - leftHeight);
        if (balanceFactor > 1) {
            return false;
        }
        return isBalanced(root.left) && isBalanced(root.right);
    }
    
}
