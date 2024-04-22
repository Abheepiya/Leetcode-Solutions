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
        if(s==" "||s == null || s.isEmpty())
        return false;
        else{
            Stack<Character> bracketHolder = new Stack<>();
            for(int i=0;i<s.length();i++){
                switch(s.charAt(i)){
                    case ' ':break;
                    case '(':
                    case '[':
                    case '{':
                    bracketHolder.push(s.charAt(i));
                    count++;
                    break;
                    case ')':
                    case ']' :
                    case '}':
                    if(bracketHolder.isEmpty())
                    return false;
                    //bracketHolder[bracketHolder.length()]
                    else if(bracketHolder.peek()!=value(s.charAt(i))){
                        return false;
                    }
                    else{
                        bracketHolder.pop();
                        count--;
                    }
                    break;
                }
            }
            
        }
        
        return count==0;
            
    }
}
