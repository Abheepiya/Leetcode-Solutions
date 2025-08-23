class Solution {
    public String clearDigits(String s) {
        // to the left of digit pop
        // do not add digit

        // do a new string
        StringBuilder ans = new StringBuilder();

        for(char c:s.toCharArray()){
            if(!Character.isDigit(c)){
                ans.append(c);
            } else {
                if(ans.length() != 0){
                    ans.deleteCharAt(ans.length()-1);
                }
            }
        }
        return ans.toString();
    }
}
