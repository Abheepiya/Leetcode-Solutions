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
    private TreeNode findMin(TreeNode root){
        if(root==null) return root;
        if(root.left!=null) root = findMin(root.left);
        return root;
    }
    private TreeNode searchDelete(TreeNode root, int key){
        if(root == null) return root;
        if(key<root.val) root.left = searchDelete(root.left,key);
        else if(key>root.val) root.right = searchDelete(root.right,key);
        else {
            // found the node, hence now find inorder successor's min node if it has 2 child
            if(root.left == null && root.right == null) {
                root = null;
                return null;
            }
            else if(root.left == null) {
                // root.val = root.right.val;
                // root.right = searchDelete(root.right, root.right.val);
                return root.right;
            }
            else if(root.right == null) {
                // root.val = root.left.val;
                // root.left = searchDelete(root.left, root.left.val);
                return root.left;
            } 
            else {
                TreeNode temp = findMin(root.right);
                root.val = temp.val;
                root.right = searchDelete(root.right, temp.val);
            }
        }
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
       root = searchDelete(root,key);
       return root; 
    }
}
