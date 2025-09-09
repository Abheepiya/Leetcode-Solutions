class Solution {
    private static boolean isVowel(char c){
        c = Character.toLowerCase(c);
        // c = c+32; : if upper
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') return true;
        return false;
    }
    public String reverseVowels(String s) {
        int left = 0, right = s.length()-1;
        char charArray[] = s.toCharArray();
        while(left<right){
            // find vowel from left
            while(left<charArray.length && !isVowel(charArray[left])) left++;
            // find vowel from right
            while(right>=0 && !isVowel(charArray[right])) right--;

            if(left<right){
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
            }
            left++;
            right--;
        }
        return new String(charArray);
    }
}
