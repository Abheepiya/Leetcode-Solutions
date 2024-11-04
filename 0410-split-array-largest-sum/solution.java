class Solution {
    public static boolean splitToK(int []nums,int k,int thresholdSum){
        int sum = 0,totalK = 1;
        for(int num : nums){
            sum+=num;
            if(sum>thresholdSum){
                totalK++;
                sum = num;
            }
            if(totalK>k) return false;
        }
        return true;

    }
    public int splitArray(int[] nums, int k) {
        // min sum/pages for each student!!
        if(nums.length<k) return -1;
        int max=Integer.MIN_VALUE,sum=0;
        for(int num:nums){
            max=Math.max(max,num);
            sum+=num;
        }
        int low = max , high = sum;
        while(low<=high){
            int mid = low + (high- low)/2;
            // find more minimum
            if(splitToK(nums,k,mid))
                high = mid - 1;
            else
                low = mid + 1;
        }
        return low;
    }
}
