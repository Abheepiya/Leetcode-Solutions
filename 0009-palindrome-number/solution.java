class Solution {
    public boolean isPalindrome(int x) {
        if(x<0 || (x!=0 && x%10 == 0)) return false;

        // reverse the number
        long reverseX = 0;
        
        for(int i = x; i!=0; i/=10){
            int digit = i%10;
            reverseX = reverseX * 10 + digit;
        }

        return x == reverseX;
    }
}
