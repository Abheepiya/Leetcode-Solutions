// class Solution {
//     private static void helper (List<List<Integer>> res,int travelIndex, int currIndex,int[] candidates, int target, HashSet<Integer> visited, int sum, List<Integer> subset){
//         if(visisted.contains(travelIndex)) return;
//         if(sum == target){
//             res.add(new ArrayList<>(subset));
//             subset.setLength(0);
//             visited.add(curIndex);
//             curIndex = 0;
//             return;
//         }
//         if(travelIndex == candidates.length || currIndex == candidates.length) {
//             curIndex = 0;
//             travelIndex+=1;
//             return;
//         }
//         subset.add(candidates[index]);
//         helper(res,travelIndex,curIndex+1,candidates,target,visited, sum + candidates[index],subset);
//         subset.remove(subset.size()-1);

//     }
//     public List<List<Integer>> combinationSum2(int[] candidates, int target) {
//         // per combination only once the candidate should be taken
//         List<List<Integer>> res = new List<ArrayList<Integer>>;
//         helper(res,0,0,Arrays.sort(candidates),target, new HashSet<Integer>(),0, new ArrayList<Integer>);
//         return res;
//     }
// }

import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(res, candidates, target, 0, new ArrayList<>());
        return res;
    }

   private static void backtrack(List<List<Integer>> res, int candidates[], int target, int index, List<Integer> list){
    if(target == 0){
        res.add(new ArrayList<>(list));
        return;
    }
    // i have to try every combination from the next
    // list.add(candidates[index]);
    for(int i = index; i<candidates.length; i++){
        // duplicates
        if(i>index && candidates[i-1] == candidates[i]) continue;
        // if the sum exceeds
        if(target<candidates[i]) break;

        // add
        list.add(candidates[i]);
        // explore
        backtrack(res, candidates, target - candidates[i], i + 1, list);
        // remove
        list.remove(list.size()-1);
    }
   }
}
