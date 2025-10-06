class Solution {
    private static void helper(int[] candidates, int index, int target, List<List<Integer>> res, List<Integer> list, int sum){
        // only if it is candidate to sum we can add to final list
        // if(index == candidates.length || sum<0) return;
        // List<Integer> list = new ArrayList<>();
        if(sum == target){
            res.add(new ArrayList<>(list));
            return;
        }
        // get the element
        // int ele = candidates[index++];
        // // add that to the list
        // list.add(ele);
        // sum+=ele;
        // helper(candidates,index,target,res,sum);
        // list.remove(ele);
        // sum-=ele;

        if (index == candidates.length || sum > target) return;
        list.add(candidates[index]); // add
       helper(candidates, index, target, res, list, sum + candidates[index]);
       list.remove(list.size()-1); // remove it

       // add next one
        helper(candidates, index + 1, target, res, list, sum);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // get sum of the candidates like all subsets check if that meets the target if it does add
        // since the solution can run in 3 loops

        // but the task is same so can use stack or the recursion like backtracking
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        helper(candidates, 0, target, res, new ArrayList<Integer>(), 0);
        return res;
    }
}
