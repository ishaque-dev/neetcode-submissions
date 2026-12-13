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
      private String recSerialise(TreeNode root, String str) {
        if (root == null) {
            return str += "null,";
        }
        str = str + root.val + ",";
        str = recSerialise(root.left, str);
        str = recSerialise(root.right, str);
        return str;
    }

    private TreeNode recDeserialise(List<String> strs) {
        if (strs.get(0).equals("null")) {
            strs.remove(0);
            return null;
        }
        TreeNode node = new TreeNode(Integer.valueOf(strs.get(0)));
        strs.remove(0);
        node.left = recDeserialise(strs);
        node.right = recDeserialise(strs);
        return node;
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
         return recSerialise(root, "");

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
         String[] strArray = data.split(",");
        List<String> strings = new LinkedList<>(Arrays.asList(strArray));
        return recDeserialise(strings);
    }
}
