class Solution {
    private void backtrack(int[] nums,List<List<Integer>> res, int index, boolean taken[], ArrayList<Integer> temp){
        // for each slot do the recursion
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }

        // for each number possible in slot run a looop
        for(int i=0;i<nums.length;i++){
            if(taken[i]) continue;

            // add the unvisited
            temp.add(nums[i]);
            taken[i] = true;

            // index represents slot position
            backtrack(nums,res,index++,taken,temp);

            // remove last added
            temp.remove(temp.size()-1);
            taken[i] = false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean taken[] = new boolean[nums.length];
        backtrack(nums,res,0,taken, new ArrayList<>());
        return res;
    }
}
