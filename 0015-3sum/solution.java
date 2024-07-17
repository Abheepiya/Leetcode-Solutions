class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    //why? : Notice that the solution set must not contain duplicate triplets.
    // Set<List<Integer>> st = new HashSet<>();
    //     for(int i=0;i<nums.length;i++){
    //         Set<Integer> hashset = new HashSet<>();
    //         for(int j=i+1;j<nums.length;j++){
    //             int third=-(nums[i]+nums[j]);
    //             if(hashset.contains(third)){
    //                 List<Integer> temp=new ArrayList<>();
    //                 temp.add(nums[i]);
    //                 temp.add(nums[j]);
    //                 temp.add(third);
    //                  temp.sort(null);//sort the list all combination of same numbers are same
    //                 st.add(temp);
    //             }
    //             //should not count it self so
    //             hashset.add(nums[j]);
    //         }
    //     }
    //     List<List<Integer>> result=new ArrayList<>(st);
    List<List<Integer>> result=new ArrayList<>();
    Arrays.sort(nums);
    for(int i=0;i<=nums.length-3;i++){
        if(i!=0&&nums[i]==nums[i-1])continue;//do nothing
        //else
        int j=i+1,k=nums.length-1;
        while(j<k){
            int sum=nums[i]+nums[j]+nums[k];
            if(sum==0){
                List<Integer> temp=new ArrayList<>();
                temp.add(nums[i]);
                temp.add(nums[j]);
                temp.add(nums[k]);
                result.add(temp);
                j++;
                k--;
                 //skip the duplicates:
                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
            }
            else if(sum<0) j++;
            else k--;
        }
    }
        return result;
    }
}
