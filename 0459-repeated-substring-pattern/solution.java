class Solution {
    public boolean repeatedSubstringPattern(String s) {
        // int n = s.length();
        // if(n==1) return false;
        // int start = n%2==0?(n/2-1):n/2, end = n-1;
        // while(start>=0 && end>=0){
        //     char left = s.charAt(start);
        //     char right = s.charAt(end);
        //     if(left!=right) return false;
        //     start--;
        //     end--;
        // }
        // return true;
        String doubled = s+s;
        String trimmed = doubled.substring(1,doubled.length()-1);
        return trimmed.contains(s);
    }
}
