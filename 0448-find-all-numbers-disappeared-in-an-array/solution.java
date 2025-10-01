class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        // find min and max
        // two number xor 
        // how to get those 2 numbers from xor
        
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i:nums){
            set.add(i);
        }

        List<Integer> list = new ArrayList<>();
        for(int i = 1; i<=nums.length; i++){
            if(!set.contains(i)) list.add(i);
        }

        return list;
    }
}
