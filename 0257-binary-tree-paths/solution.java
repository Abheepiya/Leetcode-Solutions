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
    private static void helper(TreeNode root, List<String> res, StringBuilder str){
        if(root.right == null && root.left == null) {
            res.add(str.toString());
            return;
        }

        int len = str.length();

        // str.append("->");
        // str.append(String.valueOf(root.val));
        // helper(root.left,res,str);
        // str.deleteCharAt(str.length()-1);
        // str.deleteCharAt(str.length()-1);
        // helper(root.right,res,str);

        if(root.left != null){
            str.append("->").append(root.left.val);
            helper(root.left,res,str);
            str.setLength(len); //backtrack
        }

        if(root.right != null){
            str.append("->").append(root.right.val);
            helper(root.right,res,str);
            str.setLength(len); // backtrack
        }
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        if(root == null) {
            return res;
        }
        helper(root,res, new StringBuilder(String.valueOf(root.val)));
        return res;
    }
}
