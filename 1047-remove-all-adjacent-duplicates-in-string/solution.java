class Solution {
    public String removeDuplicates(String s) {
        /*
    ArrayDeque<Character> st = new ArrayDeque<>();
        for(char c: s.toCharArray()){
            if(!st.isEmpty() && st.peek() == c){
                st.pop();
            }
            else 
                st.push(c);
        }
        //could use string builder
        StringBuilder r = new StringBuilder(st.size());
        while(!st.isEmpty()){
            r.append(st.pop());
        }
        return r.reverse().toString(); 
*/

        StringBuilder r = new StringBuilder();
        for(char c: s.toCharArray()){
            if(!r.isEmpty() && r.charAt(r.length()-1) == c)
                    r.deleteCharAt(r.length()-1);
            else 
                r.append(c);
        }
       
        return r.toString();   
    }
}
