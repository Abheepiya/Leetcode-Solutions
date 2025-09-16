class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        // if the letter in the map is in tht work skip until " "
        int count = 0;
        HashSet<Character> set = new HashSet<>();
        for(char c:brokenLetters.toCharArray()){
            set.add(c);
        }

        boolean isBroken = false;
        for(int i = 0; i<text.length(); i++){
            isBroken = false;
            char c = text.charAt(i);
            if(set.contains(c)){
                while(i<text.length() && text.charAt(i)!=' '){
                    i++;
                }
                isBroken = true;
            }
            if(i<text.length() && text.charAt(i) ==' ' && !isBroken) {
                count++;
            }
        }
        return isBroken? count : count+1;
    }
}
