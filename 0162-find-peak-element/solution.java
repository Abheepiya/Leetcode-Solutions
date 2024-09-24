class Solution {
    public int findPeakElement(int[] nums) {
        // not  corner
        // unsorted side

        // int low =0,high=nums.length-1;
        // while(low<=high){
        //     int mid = low  + (high-low)/2;
        //     if(mid!=0&&mid!=nums.length-1&&nums[mid]>nums[mid-1]&&nums[mid]>nums[mid+1]){
        //         return mid;
        //     }
        //     else if(nums[mid]>nums[high]){
        //         low = mid + 1;
        //     }
        //     else  
        //     high = mid - 1;
        // }

        // if(nums.length==1) return 0;
        // if(nums[0]>nums[1]) return 0;
        // else if (nums[nums.length-1]>nums[nums.length-2]) return nums.length-1;
        // return 0;
        if(nums.length==1) return 0;
        // for(int i=0;i<nums.length;i++){
        //     if(i==0&&nums[0]>nums[1])
        //     return 0;
        //     else if (i==nums.length-1&&nums[nums.length-2]<nums[nums.length-1])
        //     return nums.length-1;
        //     else if(i!=0 && i!=nums.length-1 && nums[i]>nums[i-1]&&nums[i]>nums[i+1])
        //     return i;
        // }
        if(nums[0]>nums[1])
            return 0;
        else if (nums[nums.length-1]>nums[nums.length-2])
            return nums.length-1;
        int low = 1,high=nums.length-2;
        // int low = 0,high=nums.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            // if(mid==0 && nums[mid]>nums[mid + 1])
            // return 0;
            // else if (mid == nums.length - 1 && nums[mid]>nums[mid-1])
            // return nums.length-1;
            // else if (mid!=0 && mid!=nums.length-1){
                if (nums[mid]>nums[mid+1]&&nums[mid]>nums[mid-1])
                return mid;
                else if(nums[mid]<nums[mid+1])
                low = mid + 1;
                // else 
                else if (nums[mid]<nums[mid-1])
                high = mid -1;
            // }
            else 
            low = low + 1;
        }
        return -1;
    }
}
