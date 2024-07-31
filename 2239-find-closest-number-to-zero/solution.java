class Solution {
    public int findClosestNumber(int[] nums) {
       //sort
       //max,min
       //run loop from 0 to max and find neraest element by increase one contains
       //run loop from 0 to min and find nearest element decrease by one
       //abs to find the diffrence between 0 and neg 0 and pos
       // with smallest diffrence return it 
       //same return biggest
       Arrays.sort(nums);
    //   int min=nums[0],max=nums[nums.length-1];
    //    HashSet<Integer> set=new HashSet<>();
    //    for(int num:nums){
    //     set.add(num);
    //    }
    int cur=Integer.MAX_VALUE;
    
        for(int i=nums.length-1;i>=0;i--){
            if(Math.abs(nums[i])<cur) cur=nums[i];
        }
       //binary search

return cur;
    }
}
