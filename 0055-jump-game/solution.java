class Solution {
    public boolean canJump(int[] nums) {
       // brute
        if(nums==null || nums.length==0 ) return false;
        if(nums.length == 1) return true;
        /*
        int i=0;
        while(i<nums.length){
            int max=Integer.MIN_VALUE,index=-1;
            for(int j=i+1;(j<nums.length&&j<=i+nums[i]);j++){
            if(j+nums[j]>max) {
                max = j + nums[j];
                index = j;
            }
            }
            if (i + nums[i] >= nums.length - 1) return true; // If we can reach the end
            if (index == -1) return false; // No possible move

            i = index;
        }
        return false;
        */
        int reachable = 0;
        for(int i=0;i<nums.length;i++){
            // if(nums[i] == 0) return false;
            if(i > reachable) return false;
            if(i + nums[i] > reachable){
                reachable = i + nums[i];
            }
            if(reachable >= nums.length-1) return true;
        }
        return false;
    }
}
