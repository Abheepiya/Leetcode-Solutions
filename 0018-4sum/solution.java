class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> st = new HashSet<>();//final result without duplicate array
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                Set<Long> hashset=new HashSet<>();//to store subsequent elements in iteration
                for(int k=j+1;k<nums.length;k++){
                    long sum=nums[i]+nums[j];
                    sum+=nums[k];
                    long forth=target-sum;
                    if(hashset.contains(forth)){
                        //to put the element into finall list 
                        List<Integer> temp=new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        temp.add((int)forth);
                        temp.sort(null);
                        st.add(temp);
                    }
                    hashset.add((long)nums[k]);
                }
            }
        }
        List<List<Integer>> result=new ArrayList(st);
        return result;
    }
}
