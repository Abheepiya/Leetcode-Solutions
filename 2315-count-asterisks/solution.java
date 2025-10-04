class Solution {
    public int countAsterisks(String s) {
        int count = 0;
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c == '*'){
                count++;
            } 
            else if (c == '|'){
                // skip the current boundary
                i++;
                while(i<s.length()){
                    c = s.charAt(i);
                    if(c=='|'){
                        break;
                    }
                    else
                        i++;
                }
            }
        }
        return count;
    }
}
