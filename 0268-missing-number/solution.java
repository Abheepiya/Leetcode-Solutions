class Solution {
    public int missingNumber(int[] nums) {
        int check=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=check)
            return check;
            check++;
        }
        return check;
    }
}
