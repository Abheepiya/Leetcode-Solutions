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
    /*
    private static TreeNode helperDraft(TreeNode root, int[] nums, int mid){
        TreeNode head = root;
        // left of mid should be put into the root's left
        for(int i=mid-1;i>=0;i--){
            root.left = new TreeNode(nums[i]);
            root = root.left;
        }
        // right of mid should be put to the root's right
        root = head;
        for(int i=mid+1;i<nums.length;i++){
            root.right = new TreeNode(nums[i]);
            root = root.right;
        }
        return head;
    }

    private static TreeNode helperAlmost(TreeNode root, int[] nums, int mid , int start, int end){
        if(start>end) return null;
        // from 0 to mid - 1
        if(mid%2!=0){
            helperAlmost(root,nums,start+(end-start)/2,start,mid-1);
        } else if ((end-mid-1%2)!=0){
            helperAlmost(root,nums,start+(end-start)/2,mid+1,end);
        }
        TreeNode head = helperDraft(root,nums,mid);
        return head;
        // from mid + 1 to n
    }
    */

    private static TreeNode helper(int[] nums,int start, int end){
        if(start>end) return null;

        int mid = start + (end-start)/2;
        TreeNode root = new TreeNode(nums[mid]);

        root.left = helper(nums,start,mid-1);
        root.right = helper(nums,mid+1,end);

        return root;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        // height balanaced
        // find mid
        int mid = nums.length/2;
        TreeNode root = new TreeNode(nums[mid]);
        return helper(nums,0,nums.length-1);     
    }
}
