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
        int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
         maxGain(root);
        return maxSum;
    }
        private int maxGain(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftGain = Math.max(maxGain(root.left), 0);
        int rightGain = Math.max(maxGain(root.right), 0);
        int sumNewPath = root.val + leftGain + rightGain;
        maxSum = Math.max(maxSum, sumNewPath);
        return root.val + Math.max(rightGain, leftGain);

    }
}
