class Solution {
    public List<Integer> majorityElement(int[] nums) {
        //HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer> result=new ArrayList<>();
        int check=nums.length/3;
        // for(int i=0;i<nums.length;i++){
        //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        // }
        // for(int element:map.keySet()){
        //     if(map.get(element)>check)
        //     result.add(element);

        // }

        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int count=1;
            int maj=nums[i];
            while(i+1<nums.length&&nums[i+1]==maj){
                count++;
                i++;
            }
            if(count>check){
                result.add(maj);
            }
            if(result.size()==2) break;
        }
        
        //n is divided into 3 parts if majority it appears more area than the divided portion
        //out of 3 parts 1 will be utilized with bit more of 2nd part then if there was another majority element it would utilized this left over area as well as the whole seperate part fully then there is no possible way by which an 3rd element can ocuupy the area
        // int element1=Integer.MIN_VALUE,element2=Integer.MIN_VALUE;
        // int count1=0,count2=0;
        // for(int i=0;i<nums.length;i++){
        //     if(count1==0 && nums[i]!=element2){
        //         element1=nums[i];
        //         count1++;
        //     }
        //     else if(nums[i]==element1) count1++;
        //     else if(count2==0 && nums[i]!=element1){
        //         count2++;
        //         element2=nums[i];
        //     }
        //     else if(nums[i]==element2) count2++;
        //     else{
        //         count1--;
        //         count2--;
        //     }
        // }
        // count1=0;
        // count2=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==element1)count1++;
        //     else if(nums[i]==element2)count2++;
        // }
        // if(count1>check)
        // result.add(element1);
        // if(count2>check)
        // result.add(element2);
         return result;
    }
}
