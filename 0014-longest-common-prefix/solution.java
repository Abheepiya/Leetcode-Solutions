class Solution {
    public String longestCommonPrefix(String[] strs) {
        /*
        // if any one of them is null then return
        if(strs.length==1) return strs[0];
        // StringBuilder str = new StringBuilder();
        StringBuilder str = new StringBuilder("");

        String  s = strs[0];
        // BASIC IDEA : compare the char of first string with char of all other string 
        // by traversing one char at time of 1st string (col)
        
        // for cols, that is for string 1 in array
        for(int i=0;i<s.length();i++){
            // for rows to find other string
            char ch = s.charAt(i);
            int count=1;
            for(int j=1;j<strs.length;j++){
                // if(i>=strs[j].length()) break;
                // equal to 1st string
                if(i<strs[j].length()&&(strs[j].charAt(i) == ch)) count++;
                else break;
            }
            // count=strs.length , all strings have that char in common
            if(count==strs.length) str.append(ch);
            else break;
        }
        // return str.length()>0?str.toString():"";
        return str.toString();
        */
  
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0]; // consider prefix as whole 1st string the reduce if it is not in the other string
        
       for(int i=1;i<strs.length;i++){
        // if prefix is not in present string, then reduce the prefix string
        while(strs[i].indexOf(prefix)!=0){
            // not = 0 that means it is not starting in that string
            prefix  = prefix.substring(0,prefix.length()-1);
            // if prefix becomes empty exit
            if(prefix.isEmpty()) return "";
        }
       }
        
        return prefix;
    }
}
