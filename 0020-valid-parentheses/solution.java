class Solution {
    public char value(char c){
        switch(c){
            case ')':
            return '(';
            case ']' :
            return '[';
            case '}':
            return '{';
            default:
             return ' ';
        }
        
    }
    public boolean isValid(String s) {
       
        int count=0;
        Stack<Character> st = new Stack<>();
        if(s==" "||s == null || s.isEmpty())
        return false;
        // else{
        //     Stack<Character> bracketHolder = new Stack<>();
        //     for(int i=0;i<s.length();i++){
        //         switch(s.charAt(i)){
        //             case ' ':break;
        //             case '(':
        //             case '[':
        //             case '{':
        //             bracketHolder.push(s.charAt(i));
        //             count++;
        //             break;
        //             case ')':
        //             case ']' :
        //             case '}':
        //             if(bracketHolder.isEmpty())
        //             return false;
        //             //bracketHolder[bracketHolder.length()]
        //             else if(bracketHolder.peek()!=value(s.charAt(i))){
        //                 return false;
        //             }
        //             else{
        //                 bracketHolder.pop();
        //                 count--;
        //             }
        //             break;
        //         }
        //     }
            
        // }
        else {
            for(int i=0;i<s.length();i++){
                char c = s.charAt(i);
                switch(c){
                    case '(':
                    case '{':
                    case '[':
                    st.push(c);
                    break;
                    case ')':
                    case '}':
                    case ']':
                    char top;
                    if(!st.isEmpty())
                    top = st.peek();
                    else return false;
                    if(top!=value(c)) return false;
                    else st.pop();
                    break;
                    default:
                    break;
                }
            }
        }
        return st.isEmpty();
        
        // return count==0;
            
    }
}
