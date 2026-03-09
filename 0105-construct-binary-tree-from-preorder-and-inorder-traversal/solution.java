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
    private int preIndex = 0;

    private TreeNode helper(int[] preorder, int[] inorder, int startIdx, int endIdx){
        // construct at last
        if(startIdx > endIdx) return null;

        TreeNode node = new TreeNode(preorder[preIndex++]);
        int index = -1;
        for(int i = startIdx; i <= endIdx; i++){
            if(inorder[i] == node.val){
                index = i;
                break;
            }
        }
        if(index==-1) return null;

        node.left = helper(preorder, inorder,startIdx, index-1);
        node.right = helper(preorder,inorder,index+1,endIdx);
        return node;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder, inorder, 0, inorder.length - 1);
    }
}
