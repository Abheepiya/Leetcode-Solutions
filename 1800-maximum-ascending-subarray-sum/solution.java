class Solution {
    public int maxAscendingSum(int[] nums) {
        if(nums.length == 1) return nums[0];
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length-1;i++){
        int sum = nums[i]; 
            for(int j=i+1;j<nums.length;j++){
                if(nums[j-1]<nums[j]){
                    sum+=nums[j];
                }
                else
                break;
            }
            maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }
}
