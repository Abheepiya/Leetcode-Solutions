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
    private boolean helper(TreeNode root, int t, int sum){
        if(root == null) return false;

        // add it and for each layer/level/node this is copy so next depth it wont be updated
        sum+=root.val;

        if(root.left == null && root.right == null){
            return sum == t;
        }

        // boolean path = false;

        // sum+=root.val; // add it
        // if(root.left!=null)
        //     return helper(root.left,t,sum); // visit it
        // if(root.right!=null)
        //    path = helper(root.right,t,sum);
        // sum-=root.val; // discard it

        // return path;

        return helper(root.left,t,sum) || helper(root.right,t,sum);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        // find all paths
        if(root==null) return false;
        return helper(root,targetSum,0);
    }
}
