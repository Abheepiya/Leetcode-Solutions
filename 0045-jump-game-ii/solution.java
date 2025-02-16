// Return the minimum number of jumps to reach nums[n - 1]. The test cases are generated such that you can reach nums[n - 1].
class Solution {
    public int jump(int[] nums) {
        if(nums == null || nums.length == 0) return -1;
        if(nums.length==1) return 0;
        int jump = 0;
        int range = 0;
        int maxDepth = 0;
        for(int i=0;i<nums.length;i++){
           // per range one jump no matter what
           // if it is the end point of current range update the jump, and new range which is maxDepth reachable
           maxDepth = Math.max(maxDepth,i+nums[i]);
           if(i == range){
            // range done, max possible jump is considered now jump
            jump++;
            // new range acc to depth
            range = maxDepth;
           }
           // after selecting next range if that range is >= to length-1
           if(range >= nums.length-1) return jump;
        }

        return 0;
    }
}
            // not in range , if it is in range should cover more distance then prev jump not considered
//  if(i+nums[i]>maxDepth){
              
//                 minJump++;
                
//                 maxDepth = i+nums[i];
//             }
//             if(maxDepth>=nums.length-1) return minJump;
