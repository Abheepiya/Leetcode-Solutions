class Solution {
    public int singleNonDuplicate(int[] nums) {
        int duplicate = Integer.MIN_VALUE;
        int xor=0;
        for(int i =0 ;i<nums.length;i++){
            // duplicate = nums[i];
            // if(nums[i-1]==duplicate)
            //     continue;
            // else 
            // return nums[i];
            xor = nums[i]^xor;
        }
        // return -1;
        return xor;
    }
}
