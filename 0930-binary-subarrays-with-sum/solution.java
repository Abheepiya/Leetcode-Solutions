class Solution {
    private int countSubarraysWithSum(int[] nums,int target){
        int count=0;
        int sum=0;
        int left=0,right=0;
        while(right<nums.length){
            sum+=nums[right];
            while(sum>target && left<=right){
                sum-=nums[left];
                left++;
            }
            // if is equal to or greater than goal, 
            // all possible subarrays till that point is given by its length
            count+=right-left+1;
            right++;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        if(goal<0) return 0;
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
        
        // PREFIX SUM : sum equal to sum, sum-goal there? -> then goal is there
        // HashMap<Integer,Integer> map = new HashMap<>();
        // map.put(0,1);
        // for(int i=0;i<nums.length;i++){
        //     sum+=nums[i];
        //     if(map.containsKey(sum-goal)) countSubArray+=map.get(sum-goal);
        //     map.put(sum,map.getOrDefault(sum,0)+1);
        // }

        // SLIDING WINDOW 

        int sum=0,zeros=0;
        int left=0,right=0;
        while(right<nums.length){
            sum+=nums[right];

            // sum > goal
            while(left<right && (sum>goal || nums[left]==0)){
                if(nums[left]==0) zeros++;
                else zeros=0;
                sum-=nums[left];
                left++;
            }

            // if is equal to goal
            if(sum==goal) {
                countSubArray += 1 + zeros;
            }
            right++;
            
        }

        return countSubArray;

        // O(2n*2) : 
        // less than or goal - all which is less than or equal to the prev number -> left out with exact goal
        // return countSubarraysWithSum(nums,goal)-countSubarraysWithSum(nums,goal-1);
    }
}
 // int temp = left;
                // while(temp<right && nums[temp]==0){
                //     temp++;
                // }
                // countSubArray+=temp-left+1;
            // if(right==nums.length-1){
            //     while(left<=right&&nums[left]==0){
            //         countSubArray++;
            //         left++;
            //     }
            // }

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
