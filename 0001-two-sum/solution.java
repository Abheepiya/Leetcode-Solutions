class Solution {
    public int[] twoSum(int[] nums, int target) {
        int result[]=new int[2];
        // for(int i=0;i<nums.length-1;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         if((nums[i]+nums[j])==target){
        //             result[0]=i;
        //             result[1]=j;
        //             break;
        //         }
        //     }
        // }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(target-nums[i])&&map.get(target-nums[i])!=i){
                result[0]=i;
                result[1]=map.get(target-nums[i]);
                break;
            }
        }    

        //to check not for this 
        // Arrays.sort(nums);
        // int left=0,right=nums.length-1,sum=0;
        // while(left<=right){
        //     sum=nums[left]+nums[right];
        //     if(sum==target){
        //         System.out.println("Present");
        //         break;
        //     }
        //     else if(sum<target){
        //         left++;
        //     }
        //     else{
        //         right--;
        //     }
        // }    
         return result;
    }

}
