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
    private static int helper(TreeNode root){
        if(root == null) return 0;
        // helper(root.right);
        // int left += helper(root.left);
        // return left;
        int sum = 0;
        if(root.left!=null && root.left.left == null && root.left.right == null){
            sum+=root.left.val;
        }

        // go to both side ka left nodes
        sum+=helper(root.left);
        sum+=helper(root.right);

        return sum;
    }
    public int sumOfLeftLeaves(TreeNode root) {
        // left childs
        int sum = helper(root);
        return sum;
    }
}
