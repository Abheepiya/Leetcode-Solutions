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
    public int minDepth(TreeNode root) {
        // not go to null but go to leaf
        // here depth is considered + 1

        // if null skip
        if(root == null) return 0;
        Queue<TreeNode> q= new LinkedList<>();
        q.add(root);
        int depth = 0;

        while(!q.isEmpty()){
            // go level wise or else sibling will have more depth
            int size = q.size();
            depth++;
            for(int i=0;i<size;i++){

                TreeNode node = q.poll();

                if(node.left == null && node.right == null){
                    return depth;
                }

                if(node.left!=null){
                    q.add(node.left);
                }

                if(node.right!=null) {
                    q.add(node.right);
                }
            }
        }

        return depth;
    }
}
