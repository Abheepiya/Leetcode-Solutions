class Solution {
    public List<List<Integer>> subsets(int[] nums) {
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
    }
}
