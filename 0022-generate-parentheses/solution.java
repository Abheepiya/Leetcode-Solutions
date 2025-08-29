class Solution {
    private static void helper(int openCounter, int closeCounter, int n, StringBuilder str, List<String> res){
        if(openCounter == n && closeCounter == n){
            res.add(str.toString());
            return;
        }

        if(openCounter<n){
            str.append('(');
            helper(openCounter + 1, closeCounter, n, str, res);
            str.deleteCharAt(str.length() - 1);
        }
        if(closeCounter<openCounter){
            str.append(')');
            helper(openCounter, closeCounter + 1, n, str, res);
            str.deleteCharAt(str.length() - 1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        helper(0,0,n,str,res);
        return res;
    }
}
