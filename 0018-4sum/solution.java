class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        // Set<List<Integer>> st = new HashSet<>();//final result without duplicate array
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         Set<Long> hashset=new HashSet<>();//to store subsequent elements in iteration
        //         for(int k=j+1;k<nums.length;k++){
        //             long sum=nums[i]+nums[j];
        //             sum+=nums[k];
        //             long forth=target-sum;
        //             if(hashset.contains(forth)){
        //                 //to put the element into finall list 
        //                 List<Integer> temp=new ArrayList<>();
        //                 temp.add(nums[i]);
        //                 temp.add(nums[j]);
        //                 temp.add(nums[k]);
        //                 temp.add((int)forth);
        //                 temp.sort(null);
        //                 st.add(temp);
        //             }
        //             hashset.add((long)nums[k]);
        //         }
        //     }
        // }
        // List<List<Integer>> result=new ArrayList(st);
         List<List<Integer>> result=new ArrayList();
        Arrays.sort(nums);
       for(int i=0;i<nums.length;i++){
        while(i!=0&&i<nums.length&&nums[i-1]==nums[i]) i++;
        for(int j=i+1;j<nums.length;j++){
            while(j!=i+1&&j<nums.length&&nums[j-1]==nums[j]) j++;
            int left=j+1,right=nums.length-1;
            while(left<right){
                long sum=nums[i]+nums[j];
                sum+=nums[left]+nums[right];
                if(sum>target){
                    right--;
                }
                else if(sum<target){
                    left++;
                }
                else if(sum==target){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[left]);
                    temp.add(nums[right]);
                    result.add(temp);
                    left++;
                    right--;
                    
                }
                while(left!=j+1&&left<right&&nums[left-1]==nums[left]) left++;
                while(right!=nums.length-1&&left<right&&nums[right+1]==nums[right]) right--;
            }
            
        }
       }
        return result;
    }
}
