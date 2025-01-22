class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        if(nums.length==1){
            if(nums[0]==goal) return 1;
            return 0;
        }
        int countSubArray=0;
        //Brute
        // for(int i=0;i<nums.length;i++){
        //     int sum=0;
        //     for(int j=i;j<nums.length;j++){
        //         sum+=nums[j];
        //         if(sum==goal) countSubArray++;
        //         else if(sum>goal) break;
        //     }
        // }

        int left=0,right=0;
        int sum=0;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(map.containsKey(sum-goal)) countSubArray+=map.get(sum-goal);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return countSubArray;
    }
}
// while(right<nums.length){
//             sum += nums[right];
//               // if greater then lessen
//             while(sum>goal && left<=right){
//                 sum-=nums[left];
//                 left++;
//             }
//             // if sum is equal to the goal 
//             // find all possible such subarrays ending with right, there can be many if the left is 0 (thts when - doesnt matter)
//             if(sum==goal){
//                 // the left needs for next subarray so till that end point all subarray do this
//                 int tempLeft = left;
//                 while(tempLeft<=right && nums[tempLeft]==0){
//                     tempLeft++;
//                 }
//                 countSubArray += tempLeft-left+1;
//             }
//             right++;

//         }
 // while(left<nums.length&&left<=right){
        //     sum+=nums[right];
        //     if(sum == goal) countSubArray++;
        //     else if(sum>goal){
        //         sum-=nums[left];
        //         left++;
        //     }
        //         if(right<nums.length-1) right++;
        //         else left++;
            
        // }
