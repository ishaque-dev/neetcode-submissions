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
    public int goodNodes(TreeNode root) {
        return countGood(root, Integer.MIN_VALUE);
    }


    private int countGood(TreeNode root, int largest) {
        if (root == null) {
            return 0;
        }
        int count = 0;
        if (root.val >= largest) {
            count = 1;
            largest = root.val;
        }
        count += countGood(root.left, largest);
        count += countGood(root.right, largest);
        return count;

    }
}
