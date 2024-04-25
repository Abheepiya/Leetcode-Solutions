class Solution {
    public boolean isPalindrome(String s) {
         ArrayList<Character> arrayString = new ArrayList<>();
         if(s.equals(" "))
         return true;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '&&(Character.isDigit(c) || Character.isLetter(c))){
                arrayString.add(Character.toLowerCase(c));
            }
            }
            int count=0;
            for(int i=0;i<arrayString.size()/2;i++){
                if(!arrayString.isEmpty()&&arrayString.get(i) == arrayString.get(arrayString.size()- 1 - i)){
                    count++;
                }
            }
            return(count==arrayString.size()/2);
                
            }
    
}
