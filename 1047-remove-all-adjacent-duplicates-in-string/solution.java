class Solution {
    public String removeDuplicates(String s) {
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

        return r.reverse().toString();   }
}
