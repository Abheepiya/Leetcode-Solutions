class Solution {
    public int maxDepth(String s) {
        // Stack sar = new Stack<>();
        // int maxNest = 0;
        int count=0,maxNest = Integer.MIN_VALUE;
        for(char c:s.toCharArray()){
            if(c=='('){
                // sar.push(c); : redundant
                count++;
                // maxNest = Math.max(count,maxNest);
            }
            else if(c==')'){
                // sar.pop(); : redundant
                count--;
            }
            maxNest = Math.max(count,maxNest);
        }
        return maxNest;
    }
}
