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
    private int helper(TreeNode root, int max){
        // maintain max in path
        int count = 0;
        if(root == null) return count;
        if(root.val >= max) count++;
        max = Math.max(max,root.val);
        count += helper(root.left,max) + helper(root.right,max);
        return count;
    }
    public int goodNodes(TreeNode root) {
        if(root.left ==null && root.right ==null) return 1;
        return helper(root, root.val);
    }
}
