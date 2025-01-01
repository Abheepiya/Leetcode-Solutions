class Solution {
    public int maxDepth(String s) {
        Stack sar = new Stack<>();
        int count=0,maxNest = 0;
        for(char c:s.toCharArray()){
            if(c=='('){
                sar.push(c);
                count++;
                maxNest = Math.max(count,maxNest);
            }
            else if(c==')'){
                sar.pop();
                count--;
            }
        }
        return maxNest;
    }
}
