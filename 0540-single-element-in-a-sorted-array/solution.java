class Solution {
    public int singleNonDuplicate(int[] nums) {
        int xor=0;
        // for(int i =1 ;i<nums.length-1;i++){
        //      xor = nums[i]^xor;
        // }
        // int i =0 ;
        // while (i<nums.length){
        //     if(i!=nums.length-1 && nums[i]==nums[i+1]){
        //         i+=2;
        //         continue;
        //     }
        //     else return nums[i];
        // }
        int low = 0,high=nums.length;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid==0 || mid == nums.length-1)
                return nums[mid];
            else if(nums[mid] == nums [mid+1] ){
                // left
                if (mid%2==0)
                low = mid + 1;
                else
                high = mid - 1;
            }
            else if(nums[mid] == nums [mid-1] ){
                // right side
                if (mid%2==0)
                high = mid - 1;
                else
                low = mid + 1;
            }
            else
            return nums[mid];
        }
        return nums[nums.length-1];
        // return xor;
    }
}
