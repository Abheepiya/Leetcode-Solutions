class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // exsists or not
        // first find the range in that range only check it
        // for each range find the hash map

        // while still within the range expand
        // add as you go, remove as ou shrink 

/* Sliding window => two pointer

        // first find intial window
        int low = 0, high = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        // if exceeds threshold then onl shrink
        // if repeated in threashold else condition then return true
        while(low<=high && high<nums.length){
            // bring to range
            if(Math.abs(low-high)>k) {
                map.put(nums[low], map.get(nums[low]) - 1);
                if(map.get(nums[low])==0) map.remove(nums[low]);
                low++;
            }
            if(!map.containsKey(nums[high])){
                map.put(nums[high],1);
            } else {
                // if repeated in range then true
                return true;
            }
            high++;
        }
        return false;

    */
        Set<Integer> set = new HashSet<>();
        for(int i =0;i<nums.length;i++){
            // if set contains it then it will not add returns false
            if(!set.add(nums[i])){
                return true;
            }
            // if it is out of intial range
            if(i>=k){
                // remove first ones
                set.remove(nums[i-k]);
            }
        }
        return false;
    }
}
