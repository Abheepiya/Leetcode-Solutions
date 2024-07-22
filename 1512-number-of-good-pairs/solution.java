class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count=0;
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         if(nums[i]==nums[j]) count++;
        //     }
        // }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            //intially zero ways i can combine it
            int ways=map.getOrDefault(nums[i],0);
            count+=ways;
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        return count;
    }
}
