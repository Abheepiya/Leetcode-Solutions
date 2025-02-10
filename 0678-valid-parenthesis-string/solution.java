class Solution {
    public boolean checkValidString(String s) {
        if(s.equals("") ||s.equals(" ")) return false;
        // if star also push
        Stack<Integer> openStack = new Stack<>();
        Stack<Integer> starStack = new Stack<>();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='('){
                openStack.push(i);
            }
            else if(c=='*'){
                starStack.push(i);
            }
            else{
                if(!openStack.isEmpty()){
                    openStack.pop();
                }
                else if(openStack.isEmpty() && !starStack.isEmpty()){
                    starStack.pop();
                }
                else
                return false;
            }
        }
        while(!openStack.isEmpty() && !starStack.isEmpty()){
            // if the ( is there, * should be considered as ) and should come after (
            if(openStack.peek()<starStack.peek()){
                openStack.pop();
                starStack.pop();
            }
            else
            return false;
        }
       return openStack.isEmpty();
    }
}
/*
 Stack<Character> st = new Stack<>();
        int starCount = 0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if (c == '('){
                st.push(c);
            }
            else if (c=='*'){
                starCount++;
            }
            else {
                if(!st.isEmpty()){
                    st.pop();
                }
                else if(st.isEmpty()){
                    if(starCount>0){
                        starCount--;
                    }
                    else
                    return false;
                }
            }
        }
        while(!st.isEmpty() && starCount>0){
            st.pop();
            starCount--;
        }
        return st.isEmpty()?true:false;
    */
