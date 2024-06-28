class Solution {
    public int majorityElement(int[] nums) {
        HashMap <Integer,Integer> map=new HashMap<>();
        int n=nums.length,check=n/2,result=-1;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        // for(int i=0;i<n;i++){
        //     if(map.get(nums[i])>=check)
        //     result=nums[i];
        // }

        // for(int element:map.keySet())
        //  if(map.get(element)>check){
        //     result=element;
        //     break;//considering fact that there is only one solution
        //  }

        if(nums.length==1) return nums[0];
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            int count=0;
            while(i+1<n&&nums[i]==nums[i+1]){
                count++;
                i++;
            }
            if(count>=check)
            result=nums[i-1];
        }
        return result;
    }
}
