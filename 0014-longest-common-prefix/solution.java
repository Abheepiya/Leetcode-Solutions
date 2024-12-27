class Solution {
    public String longestCommonPrefix(String[] strs) {
        // if any one of them is  null then return
        if(strs.length==1) return strs[0];
        StringBuilder str = new StringBuilder("");
        String  s = strs[0];
        // for cols that is string
        for(int i=0;i<s.length();i++){
            // for rows
            char ch = s.charAt(i);
            int count=1;
            for(int j=1;j<strs.length;j++){
                if(i>=strs[j].length()) break;
                // equal to 1st string
                else if(strs[j].charAt(i) == ch) count++;
                else break;
            }
            // count=strs.length , all strings have that char in common
            if(count==strs.length) str.append(ch);
            else break;
        }
        // return str.length()>0?str.toString():"";
        return str.toString();
    }
}
