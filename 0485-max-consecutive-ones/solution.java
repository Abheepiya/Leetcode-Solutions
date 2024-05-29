class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0,currentOnes=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
            currentOnes++;
            if(currentOnes>max)
            max=currentOnes;
            }
            else{
                currentOnes=0;
            }
        }
        return max;
    }
}
