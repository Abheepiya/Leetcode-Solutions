class Solution {
    public int rob(int[] nums) {


        //only one element or no element
        if(nums.length<=1)
        return nums[0];

/*

        //if there are many elements then
        int dp[]=new int[nums.length];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            //skip i-1th element/house
            int lastConsidered=nums[i]+dp[i-2];
            //sub problem of size i-1 which is previously solved considering the constraint of adjacency
            int lastNotConsidered=dp[i-1];
            //which combination gives max output
            dp[i]=Math.max(lastConsidered,lastNotConsidered);
        }
       return dp[nums.length-1];
*/

int immediatePrev=Math.max(nums[0],nums[1]);
int prev=nums[0];
for(int i=2;i<nums.length;i++){
    int temp=immediatePrev;//next this will be prev so store this to update
    immediatePrev=Math.max(nums[i]+prev,immediatePrev);
    prev=temp;
}
return immediatePrev;
    }
}

//https://leetcode.com/problems/house-robber/solutions/156523/From-good-to-great.-How-to-approach-most-of-DP-problems
