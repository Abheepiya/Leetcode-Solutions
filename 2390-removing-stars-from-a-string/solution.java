// Remove the closest non-star character to its left, as well as remove the star itself.
// From left push, when encounter the star pop it
// if non star push star pop

class Solution {
    public String removeStars(String s) {
        Stack <Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();

        for(char c: s.toCharArray()){
            if(c!='*') st.push(c);
            else {
                if(!st.isEmpty()) st.pop();
            }
        }
        while(!st.isEmpty()) {
            str.append(st.pop());
        }
        return str.reverse().toString();
    }
}
