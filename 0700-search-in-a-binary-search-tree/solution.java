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
    public TreeNode searchBST(TreeNode root, int val) {
        /*
        TreeNode tempRoot = root;
        while(tempRoot!=null){
            if (tempRoot.val == val) return tempRoot;
            else if (tempRoot.val<val) tempRoot = tempRoot.right;
            else tempRoot = tempRoot.left;
        }
        TreeNode temp = null;
        return temp;
        */
        if(root == null|| root.val == val) return root;
        TreeNode temp = null;
        if(root.val<val) temp = searchBST(root.right,val);
        else temp = searchBST(root.left,val);
        return temp;
    }
}
