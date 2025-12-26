class Solution {
    public int majorityElement(int[] nums) {
        //HashMap <Integer,Integer> map=new HashMap<>();
        int n=nums.length,check=n/2,result=-1;
        // for(int i=0;i<n;i++){
        //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        // }
        // for(int i=0;i<n;i++){
        //     if(map.get(nums[i])>check)
        //     result=nums[i];
        // }

        // for(int element:map.keySet())
        //  if(map.get(element)>check){
        //     result=element;
        //     break;//considering fact that there is only one solution
        //  }

        //if its the only element present resturn it
         //if(nums.length==1) return nums[0];
        // Arrays.sort(nums);
        // for(int i=0;i<n;i++){
        //     int count=1;
        //     // Count the occurrences of nums[i]
        //     while(i+1<n&&nums[i]==nums[i+1]){
        //         count++;
        //         i++;
        //     }
        //     // Check if the current element is the majority element
        //     if(count>check){
        //           result=nums[i-1];
        //           break;
        //     }
        // }

        //  for (int i = 0; i < n; i++) {
        //     //selected element is v[i]
        //     int count = 0;
        //     for (int j = 0; j < n; j++) {
        //         // counting the frequency of v[i]
        //         if (nums[j] == nums[i]) {
        //             count++;
        //         }
        //     }

        //     // check if frquency is greater than n/2:
        //     if (count > check){
        //         result= nums[i];
        //         break;
        //     }
        // }

        int count=0,majority=-1;
        for(int i=0;i<n;i++){
            if(count==0){
                majority=nums[i];
                count++;
            }
            else if (nums[i]==majority){
                count++;
            }
            else{
                count--;
            }
        }
        //to verify
        count=0;
        for(int num : nums){
            if(num==majority)
            count++;
        }
        if(count>check)
         result=majority;
        return result;
    }
}
