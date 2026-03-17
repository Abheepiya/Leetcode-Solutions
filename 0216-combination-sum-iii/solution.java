class Solution {
    private List<List<Integer>> helper(int k, int n, int sum, int start, List<Integer> temp){
        List<List<Integer>> res = new ArrayList<>();
        if(temp.size() == k){
            if(sum == n)
                res.add(new ArrayList<>(temp));
            return res;
        }
        if(sum > n) return res;
        for(int i=start;i<=9;i++){
            // if(temp.contains(i)) continue;

            // add it
            temp.add(i);
            // sum+=i;

            // explore
            res.addAll(helper(k, n, sum+i, i+1, temp));

            //backtrack
            temp.remove(temp.size()-1);
            // sum-=i;
        }
        return res;
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        // include remove include remove -> backtrack
        // list from 1 to 9 i have to send
        // current sum
        // if k == current depth
        // places for loop
        // if size of the current list == k return if sum = n add and return
        return helper(k, n, 0, 1, new ArrayList<>());
    }
}
