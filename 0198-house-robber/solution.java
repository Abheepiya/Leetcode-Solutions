class Solution {
    public int rob(int[] nums) {
        if(nums.length<=1)
        return nums[0];

        //if there are many elements then
        int dp[]=new int[nums.length];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            int lastConsidered=nums[i]+dp[i-2];//skip i-1th element/house
            int lastNotConsidered=dp[i-1];//sb problem of size i-1 which is previously solved considering the constraint
            dp[i]=Math.max(lastConsidered,lastNotConsidered);
        }
       return dp[nums.length-1];
    }
}
