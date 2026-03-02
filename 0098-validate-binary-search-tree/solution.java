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
    private Integer prev = null;
    private boolean isValid(TreeNode root){
        if(root == null) return true;
        // if(root.left!=null && root.left.val>=root.val) return false;
        // if(root.right!=null && root.right.val<=root.val) return false;
        // return isValid(root.left) && isValid(root.right);
        if(!isValid(root.left)) return false;
        if(prev!=null && prev>=root.val) return false;
        prev = root.val;
        return isValid(root.right);
    }

    private boolean validate(TreeNode root, Integer min, Integer max){
        if(root == null) return true;
        // should be min<val<max
        if(min!=null && min>=root.val) return false;
        if(max!=null && max<=root.val) return false;
        return validate(root.left,min,root.val) && validate(root.right,root.val,max);
    }
    public boolean isValidBST(TreeNode root) {
        // traverse and see if it is not return false;
        if(root!=null && root.left == null && root.right == null) return true;

    //   return isValid(root);
      return validate(root,null,null);
    }
}
