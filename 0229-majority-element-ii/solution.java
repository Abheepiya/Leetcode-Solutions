class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // HashMap<Integer,Integer> map=new HashMap<>();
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
        return result;
    }
}
