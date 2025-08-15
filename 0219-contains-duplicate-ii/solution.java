class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // exsists or not
        // first find the range in that range only check it
        // for each range find the hash map

        // while still within the range expand
        // add as you go, remove as ou shrink 

        // first find intial window
        int low = 0, high = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        // if exceeds threshold then onl shrink
        // if repeated in threashold else condition then return true
        while(low<=high && high<nums.length){
            if(Math.abs(low-high)>k) {
                map.put(nums[low], map.get(nums[low]) - 1);
                if(map.get(nums[low])==0) map.remove(nums[low]);
                low++;
            }
            if(!map.containsKey(nums[high])){
                map.put(nums[high],1);
            } else {
                map.put(nums[high], map.get(nums[high]) + 1);
                return true;
            }
            high++;
        }
        return false;
    }
}
