class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int niceSubarray=0;
        // for(int i=0;i<nums.length;i++){
        //     int count=0;
        //     for(int j=i;j<nums.length;j++){
        //         if(nums[j]%2!=0) count++;
        //         if(count==k) niceSubarray++;
        //         else if(count>k)break;
        //     }
        // }
        int left=0,right=0;
        int oddCount=0;
        while(right<nums.length){
            if(nums[right]%2!=0) oddCount++;
            while(oddCount>k && left<=right){
                if(nums[left]%2!=0) oddCount--;
                left++;
            }
            if(oddCount==k) {
                int tempLeft = left;
                // when number is even sub array can be formed ending till this odd number which made oddcount=k
                while(tempLeft<=right && nums[tempLeft]%2==0){
                    tempLeft++;
                }
                niceSubarray += tempLeft-left+1;
            }
            right++;
        }
        
        return niceSubarray;
    }
}
