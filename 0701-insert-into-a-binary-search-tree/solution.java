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
 /*
  Queue<TreeNode> q = new LinkedList<>();
       q.add(root);
       while(!q.isEmpty()){
        int size = q.size();
        for(int i=0;i<size;i++){
            TreeNode main = q.poll();
            if(main == null) continue;
            if(main.left == null) {
                main.left = node;
                return;
            }
            else 
                q.add(main.left);
            if(main.right == null) {
                main.right = node;
                return;
            }
            else
                q.add(main.right);
        }
       }
*/

class Solution {
    private TreeNode bst(TreeNode root, int val){
       if(root==null) return new TreeNode(val);
       if(val<root.val) 
        root.left = bst(root.left,val);
       else if(val>root.val)
        root.right = bst(root.right,val);
        return root;
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null) return new TreeNode(val);
       // level order you put
       // if left is null put there if right is null put there
       bst(root,val);
       return root; 
    }
}
