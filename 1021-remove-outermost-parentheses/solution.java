class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int counter = 0;
        for(int i=0;i<s.length();i++){
            char charPar = s.charAt(i);
            if(charPar==')') counter--;
            if(counter!=0) ans.append(charPar);
            if(charPar=='(') counter++;
        }
        return ans.toString();
    }
}
