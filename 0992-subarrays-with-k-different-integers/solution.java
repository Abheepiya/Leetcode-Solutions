class Solution {
    private static int atmost(int target,int nums[]){
        int left=0,right=0;
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(;right<nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            while(map.size()>target){
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0) map.remove(nums[left]);
                left++;
            }
            // atmost so calculate everything <= the target!! We use 2 times function call :)
            count+=right-left;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        if(k==0) return -1;

        // brute check every sub array

        // Number of substring with k distinct char so atmost might work
        return atmost(k,nums) - atmost(k - 1, nums);
    }
}
