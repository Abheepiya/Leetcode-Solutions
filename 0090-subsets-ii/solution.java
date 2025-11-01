class Solution {
    // private static void helper(int[] nums, int index, List<Integer> arr, Set<List<Integer>> set){
    //     if(index == nums.length) return;
    //     set.add(new ArrayList<>(nums[index]));
    //     arr.add(nums[index]);
    //     helper(nums,index+1,arr,set);
    //     set.add(arr);
    //     arr.remove(arr.size()-1);
    // }
    private void helper(int[] nums, int index, List<Integer> arr, Set<List<Integer>> set) {
        if (index == nums.length) {
            set.add(new ArrayList<>(arr));
            return;
        }

        // Include current element
        arr.add(nums[index]);
        helper(nums, index + 1, arr, set);

        // Exclude current element
        arr.remove(arr.size() - 1);
        helper(nums, index + 1, arr, set);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();
        helper(nums,0,new ArrayList<>(),set);
        List<List<Integer>> res = new ArrayList<>(set);
        return res;
    }
}
