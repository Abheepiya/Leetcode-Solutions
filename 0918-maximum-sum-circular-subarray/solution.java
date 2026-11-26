class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int cmax = 0;
        int cmin = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int total = 0;

        for (int num:nums){
            cmax = Math.max(cmax + num, num);
            max = Math.max(cmax, max);

            cmin = Math.min(cmin + num, num);
            min = Math.min(cmin, min);

            total+=num;
        }
        // if the maxium got itself is negative then all are neg
        if (max<0)
            return max;

        // else exclude the min sub to get the maxium sum, or check wehter including all gives the max sum
        // removing min gives maxium? or including all gives max?
        return Math.max(max, total - min);
    }
}

        // int maxn = Integer.MIN_VALUE;
        // int count = 0;
        // for (int n:nums){
        //     if (n<0){
        //         count++;
        //         maxn = Math.max(maxn,n);
        //     }      
        // }

        // if(count == nums.length) return maxn;

        // // go straighy
        // for(int n:nums){
        //     if(n<0 && count%2!=0) continue;
        //     cs+=n;
        //     cs=Math.max(cs,n);
        //     max=Math.max(cs,max);
        // }

        // cs = nums[nums.length-1];
        // for(int i = 0; i<nums.length-1;i++){
        //     int n = nums[i];
        //     cs+=n;
        //     cs=Math.max(cs,n);
        //     max=Math.max(cs,max);
        // }
