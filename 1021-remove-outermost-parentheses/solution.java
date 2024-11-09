class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        // int counter = 0;
        // for(int i=0;i<s.length();i++){
        //     char charPar = s.charAt(i);
        //     if(charPar==')') counter--;
        //     if(counter!=0) ans.append(charPar);
        //     if(charPar=='(') counter++;
        // }
        Stack stack = new Stack();
          for(int i=0;i<s.length();i++){
            char charPar = s.charAt(i);
            if(charPar==')') stack.pop();
            if(!stack.empty()) {
            ans.append(charPar);
            }
            if(charPar=='(') stack.push(charPar);;
        }
        return ans.toString();
    }
}
