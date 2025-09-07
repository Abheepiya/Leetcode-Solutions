class Solution { 
    private static void helper(List<List<Integer>> list, int nums[],int index, ArrayList<Integer> temp){
        if(index == nums.length){
            return;
        }
        temp.add(nums[index]);
        list.add(new ArrayList<>(temp));

        helper(list, nums, index+1, temp);

        // backtrack
        temp.remove(temp.size() - 1);

        helper(list, nums, index+1, temp);
    }
    public List<List<Integer>> subsets(int[] nums) {
        /*
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // Start with an empty subset

        for (int num : nums) {
            int size = result.size(); // Get current size before modifying the list
            for (int i = 0; i < size; i++) {
                // Create a new subset by adding the current number to existing subsets
                List<Integer> newSubset = new ArrayList<>(result.get(i));
                newSubset.add(num);
                result.add(newSubset);
            }
        }
        return result;
        */
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        result.add(new ArrayList<>());
        helper(result,nums,0, new ArrayList<>());
        return result;
    }
}
