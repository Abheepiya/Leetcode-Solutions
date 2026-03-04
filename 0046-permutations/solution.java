class Solution {
    private void swap(int nums[],int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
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
    private List<List<Integer>> backtrack_return(int[] nums, int index, ArrayList<Integer> temp){
        // for each slot do the recursion
        List<List<Integer>> res = new ArrayList<>();
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return res;
        }

        // for each number possible in slot run a looop
        for(int i=0;i<nums.length;i++){
            if(temp.contains(nums[i])) continue;

            // add the number in the slot
            temp.add(nums[i]);

            // index represents slot position
            res.addAll(backtrack_return(nums,index++,temp));

            // remove last added
            temp.remove(temp.size()-1);
        }
        return res;
    }
    private List<List<Integer>> backtrack_swap(int[] nums, int index){
        List<List<Integer>> res = new ArrayList<>();

        if(index==nums.length-1){
            res.add(Arrays.stream(nums).boxed().collect(Collectors.toList()));
            return res;
        }

        for(int i=index;i<nums.length;i++){
            // don't give damn about the considered slot, I cannot use it
            // we need the permutation with present index number in that slot too, start from index
            swap(nums,index,i);

            index++;
            res.addAll(backtrack_swap(nums,index));
            index--; 
            
            // we reswap it to get the arr intact
            swap(nums,index,i);
        }

        return res;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean taken[] = new boolean[nums.length];
        // backtrack(nums,res,0,taken, new ArrayList<>());
        // return res;
        // return backtrack_return(nums,0, new ArrayList<>());
        return backtrack_swap(nums,0);
    }
}
