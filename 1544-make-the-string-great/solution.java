class Solution {
    public String makeGood(String s) {
        // two way i have to check i think
        // current one is Caps of prev or Small of prev have to check

        if (s.length()==1) return s;

        // Stack<Character> st = new Stack<>();

        // for(char c: s.toCharArray()){
        //     if(st.isEmpty()){
        //         st.push(c);
        //         continue;
        //     }
        //     char top = st.peek();
        //     // they should be same and cross compare
        //     if((Character.toLowerCase(top)==Character.toLowerCase(c)) && ((Character.isUpperCase(top) && Character.isLowerCase(c)) || (Character.isLowerCase(top) && Character.isUpperCase(c)))){
        //         // pop prev one
        //         st.pop();
        //     } else {
        //         st.push(c);
        //     }
        // }

        // return st.stream().map(Object::toString).collect(java.util.stream.Collectors.joining(""));

        // StringBuilder sb = new StringBuilder();

        // for(char c: s.toCharArray()){
        //     if(sb.length() == 0){
        //         sb.append(c);
        //         continue;
        //     }
        //     char top = sb.charAt(sb.length()-1);
        //     // they should be same and cross compare
        //     if((Character.toLowerCase(top)==Character.toLowerCase(c)) && ((Character.isUpperCase(top) && Character.isLowerCase(c)) || (Character.isLowerCase(top) && Character.isUpperCase(c)))){
        //         // pop prev one
        //         sb.deleteCharAt(sb.length() - 1); 
        //     } else {
        //         sb.append(c);
        //     }

        // }
        
        // return sb.toString();

        // Fast exit for empty or single-character strings
        if (s.length() <= 1) return s;

        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            int len = sb.length();
            
            // Check if 'sb' is not empty AND 'top' and 'c' are the same letter with opposite cases
            if (len > 0 && Math.abs(sb.charAt(len - 1) - c) == 32) {
                sb.deleteCharAt(len - 1); // Pop the top
            } else {
                sb.append(c);            // Push current character
            }
        }
        
        return sb.toString();
    }
}
