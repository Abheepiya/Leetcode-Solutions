class Solution {
    public boolean checkValidString(String s) {
        if(s.equals("") ||s.equals(" ")) return false;
        // if star also push
        // Brute
        /*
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
     */

    /* recursive is possible to try out all possible wayy for * as empty,(,) => 3^n
    - if it is ( -> count+1
    - elseif ) -> count-1
    - else do all 3
    => optimize memo,DP
    */

    // range of the values since * can be as ) * ( i.e -1 0 1
    int low = 0, high = 0;
    for (char c : s.toCharArray()) {
        if(c=='('){
            // increase the count of both
            low++;
            high++; // we need ) to compansate in future
        }
        else if(c==')'){
            low--;
            high--;
            // compansation
        }
        else{
            // range from 0 to 1
            low--;
            high++; 
        }
        if(low<0) low = 0;
        if(high<0) return false;
    }
       return low==0;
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
