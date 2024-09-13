class Solution {
    public int search(int[] nums, int target) {
        // HashMap <Integer,Integer> map = new HashMap<>();
        // for(int i=0;i<nums.length;i++){
        //     map.put(nums[i],i);
        // }
        // Arrays.sort(nums);
        // int low=0,high=nums.length-1;
        // while(low<=high){
        //     int mid=low+(high-low)/2;
        //     if(nums[mid]==target){
        //         return map.get(nums[mid]);
        //     }
        //     else if(nums[mid]<target){
        //         low=mid+1;
        //     }
        //     else{
        //         high=mid-1;
        //     }
        // }

        int low=0,high=nums.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target)
                return mid;
                // right half is sorted
            else if(nums[mid]<=nums[high]){
                // present in range
                if(nums[mid]<=target&&target<=nums[high])
                    low=mid+1;
                else
                    high=mid-1;
            }
            // left half is sorted
            else {
                // present in range
                if(nums[low]<=target&&target<=nums[mid])
                    high=mid-1;
                else
                    low=mid+1;
            }
        }
        return -1;
    }
}
