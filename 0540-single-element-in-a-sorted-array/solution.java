class Solution {
    public int singleNonDuplicate(int[] nums) {
        int xor=0;
        // for(int i =1 ;i<nums.length-1;i++){
        //      xor = nums[i]^xor;
        // }
        int i =0 ;
        while (i<nums.length){
            if(i!=nums.length-1 && nums[i]==nums[i+1]){
                i+=2;
                continue;
            }
            else return nums[i];
        }
        return nums[nums.length-1];
        // return xor;
    }
}
