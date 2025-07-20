class Solution {
    
    private static HashMap<Integer,Integer> map = new HashMap<>(); //memo
    public int fib(int n) {
       if(n==0||n==1) {
           map.put(n,n);
            return n;
       }
        else if(map.containsKey(n)) return map.get(n);
        int ans = fib(n-1)+fib(n-2);
        map.put(n,ans);
       return ans;
    }
}
