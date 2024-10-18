class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int min = Integer.MAX_VALUE,max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            min = Math.min(nums[i],min);
            max = Math.max(nums[i],max);
        }
    //    for(int div=1;div<=max;div++){
        int low = 1,high=max;
        while(low<=high){
            int mid = low +(high-low)/2;

            int sum = 0;
             for(int i=0;i<nums.length;i++){
                // sum+= Math.ceil((double)nums[i]/(double)div);
                sum+= Math.ceil((double)nums[i]/(double)mid);
            }
        // if(sum<=threshold) return div;
        if(sum<=threshold)
        high = mid - 1;
        else
        low = mid + 1;
       }
    //    return -1;
    return low;
    }
}
