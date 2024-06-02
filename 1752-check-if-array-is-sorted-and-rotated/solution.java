class Solution {
    public boolean check(int[] nums) {
        // for(int x=0;x<nums.length;x++){
        //     int count=0;
        //     for(int i=1;i<nums.length;i++){
        //         int index=(i+x)%nums.length;
        //         if(index!=0&&nums[index-1]<=nums[index])
        //         count++;
        //         else if(index==0&&nums[index]<=nums[index+1]){
        //             count++;
        //             i++;
        //         }
        //     }
        //     if(count==nums.length-1) return true;
        // }
        // return false;
        int count=0;

        //check how many jumps
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]>nums[i])
            count++;
        }
        //should be
        if(nums[nums.length-1]>nums[0])
        count++;
        return count<=1;
    }
}
