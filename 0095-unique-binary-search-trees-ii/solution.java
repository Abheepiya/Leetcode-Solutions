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
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) return new ArrayList<>();
        return helper(1, n);
    }

    private List<TreeNode> helper(int start, int end) {
        List<TreeNode> tree = new ArrayList<>();
        if(end<start){
            tree.add(null);
            return tree;
        }

        // make every node from start to end as root ans identify its left and right tree
        for(int i = start; i <= end; i++){
            List<TreeNode> leftTree = helper(start, i-1);
            List<TreeNode> rightTree = helper(i+1 , end);

            // any left tree which is left to left of current root will be left only, same for right
            for(TreeNode l: leftTree){
                for(TreeNode r: rightTree){
                    TreeNode root = new TreeNode(i);
                    root.left = l;
                    root.right = r;
                    tree.add(root);
                }
            }
        }
        return tree;
    }
}
