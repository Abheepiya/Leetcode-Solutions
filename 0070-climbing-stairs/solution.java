class Solution {
    private static HashMap<Integer,Integer> map = new HashMap<>();
    public int climbStairs(int n) {
        if(n==1|| n==2 ) {
            map.put(n,n);
            return n;
        }
        else if(map.containsKey(n)) return map.get(n);
        int ans = climbStairs(n-1) + climbStairs(n-2);
        map.put(n,ans);
        return ans;
    }
}
