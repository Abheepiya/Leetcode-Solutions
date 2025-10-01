class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        // find min and max
        // two number xor 
        // how to get those 2 numbers from xor
        
        // HashSet<Integer> set = new HashSet<Integer>();
        // for(int i:nums){
        //     set.add(i);
        // }

        // go to that index and make it visited, meaning that element is already present
        // repeated also no bother
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]) - 1; // index where this number should map
            if (nums[val] > 0) {
                nums[val] = -nums[val]; // mark visited
            }
        }

        // if not marked yesh that is the missing
        List<Integer> list = new ArrayList<>();
        // for(int i = 1; i<=nums.length; i++){
        //     if(!set.contains(i)) list.add(i);
        // }
        for(int i = 0; i<nums.length; i++){
            if(nums[i]>0)
                list.add(i+1);
        }

        return list;
    }
}
