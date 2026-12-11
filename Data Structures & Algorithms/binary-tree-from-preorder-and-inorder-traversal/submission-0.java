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
         Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        TreeNode node = makeTree(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, map);
        return node;
    }
        private TreeNode makeTree(int[] preorder, int preStart, int preEnd, int[] inOrder, int inStart, int inEnd,
            Map<Integer, Integer> map) {

        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);
        int indexOfRootInInorder = map.get(root.val);
        int leftSubtreeSize = indexOfRootInInorder - inStart;

        root.left = makeTree(preorder, preStart + 1, preStart + leftSubtreeSize, inOrder, inStart,
                indexOfRootInInorder - 1, map);
        root.right = makeTree(preorder, preStart + 1 + leftSubtreeSize, preEnd, inOrder,
                indexOfRootInInorder + 1, inEnd,
                map);

        return root;
    }
    
}
