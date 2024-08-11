class Solution {
    public int unequalTriplets(int[] nums) {
        // int count=0;
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         for(int k=j+1;k<nums.length;k++){
        //             if(nums[i]!=nums[j]&&nums[j]!=nums[k]&&nums[i]!=nums[k])
        //             count++;
        //         }
        //     }
        // }
        // return count;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int left=0;
        int right=nums.length;
        //think it is sorted and we skip by number of frequencies so one distinct element considered only once
        int count=0;
        for(Integer key:map.keySet()){
            int value=map.get(key);
            right-=value;
            count+=left*value*right;
            left+=value;
        }
        return count;
    }
}
