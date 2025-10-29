class Solution {
    public String toLowerCase(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i = 0; i<s.length(); i++){
            char c = str.charAt(i);
            if(c>='A' && c<='Z')
                str.setCharAt(i, (char) (c + 32));
        }
        return str.toString();
    }
}
