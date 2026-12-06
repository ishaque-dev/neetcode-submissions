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
        List<List<Integer>> answer = new ArrayList<>();

        if (root == null) {
            return answer;
        }

        bfs(root, 0, answer);
        return answer;
    }
    private void bfs(TreeNode node, int level, List<List<Integer>> answer) {
        if (answer.size() == level) {
            answer.add(new ArrayList<>());
        }

        answer.get(level).add(node.val);

        if (node.left != null) {
            bfs(node.left, level + 1, answer);
        }

        if (node.right != null) {
            bfs(node.right, level + 1, answer);
        }
    }
}
