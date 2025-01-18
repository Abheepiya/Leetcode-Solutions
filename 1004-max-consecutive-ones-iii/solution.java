class Solution {
    public int longestOnes(int[] nums, int k) {
        int max=0;
        int left=0,right=0,esc=k;
        while(right<nums.length){
            if(nums[right]==0) esc--;
            // while(esc<0){
            //     if(nums[left]==0) esc++;
            //     left++;
            // }
            if(esc<0){
                if(nums[left]==0) esc++;
                left++;
            }
            max = Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}
// for(int i=0;i<nums.length;i++){
//             int count =0;
//             int j=i;
//             int esc = k;
//             while(j<nums.length){
//                 if(nums[j]==1)
//                 count++;
//                 else if(nums[j]==0)
//                 {
//                      if (esc > 0) {
//                         count++;
//                         esc--; // Use one flip
//                     } else {
//                         break; // Can't flip more zeros
//                     }
//                 }
//                 j++;
//             }
//             max=Math.max(count,max);
//         }
