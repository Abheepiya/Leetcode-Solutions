class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE,i;
        // for(i=0;i<nums.length;i++){//start
        //     int sum=0;
        //     for(int j=i;j<nums.length;j++){//end
        //         sum+=nums[j];
        //         if(sum>=target){
        //             min=Math.min(min,j-i+1);
        //         }
        //     }
        // }
        // HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;

        // for(i=0;i<nums.length;i++){
        //     sum+=nums[i];
        //     if(nums[i]==target) min=1;
        //     if(map.containsKey(sum-target)){
        //         min=Math.min(min,i-map.get(sum-target));
        //     }
        //     map.put(sum,i);
        //     if(sum>=target){
        //         min=Math.min(min,i+1);
        //     } 
        // }

        int left=0,right=0;
        while(left<=right&&right<nums.length){
            sum+=nums[right];
            while(left<=right&&sum>target){
                 min=Math.min(min,right-left+1);
                sum-=nums[left];
                left++;
            }
            if(sum==target)
            min=Math.min(min,right-left+1);
            right++;
        }
        if(right==nums.length&&min==Integer.MAX_VALUE)//i
        min=0;
        return min;
    }
}
