class Solution {
    private static int palindromeLength(int left,int right,String str){
        // breaks when not equal so length will be from left+1 to right-1 => right-left-1;
        while(left>=0 && right<str.length() && str.charAt(left)==str.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
    public String longestPalindrome(String s) {
        // loop through all string char
        // inside thathave 2 pointers
        // low = i th char, high to last char in string
        // if low and high match move low and high pointer inwords until they dont cross
        // start = low, end = high at this point
        // when low!=i found someone from right and present low!=high then break;
        //if low!=high bring high -- 

        if (s.length()<=1) return s;
        
        // char ch [] = s.toCharArray();
        // int minStart = 0,maxEnd = 0, longest = 0,n=ch.length;
        // for(int i=0;i<ch.length;i++){
        //     int left = i, right = ch.length-1;
        //     int start = -1,end=-1;
        //     int count=0;
        //     while(left<=right){
        //         if(ch[left]==ch[right]){
        //             if(left==i) {
        //             start = left;
        //             end = right;
        //             }
        //             left++;
        //             right--;
        //         }
        //         else if(ch[left]!=ch[right]) {
        //             count++;
        //             right = n-1-count;
        //             start = -1;
        //             end=-1;
        //             left = i;
        //         }
        //     }
        //     // broke after the cross and this is the longest string palindrome
        //     if(start!=-1 && end!=-1 && (end-start+1)>longest){
        //         minStart = start;
        //         maxEnd = end;
        //         longest = end-start+1;
        //     }
        // }
        // return s.substring(minStart,maxEnd+1);
// --------------------------------------- APPROACH 2 -------------------------------------------------------
        // from center expand 
        // center can be a single element if length is odd
        // or 2 element combined if the the length is odd

        // start from 2nd element end in last but one element so that it is a valid center --> wrong
        // we dont know wether it is odd length or even, calculate both assuming both possiblity
        // which ever yields to longer substring consider it

        int start = 0,end = 0;
        // for center assumption
        for(int i=0;i<s.length();i++){
            // if length is odd
            int len1 = palindromeLength(i,i,s);
            // if length is even
            int len2 = palindromeLength(i,i+1,s);
            // the one with largest length
            int len = Math.max(len1,len2);

            // if the current length is greater than exisiting palindrome substring
            if(len>end-start){
                start = i - (len - 1)/2;
                end = i + (len/2);
            }
        }
        return s.substring(start,end+1);
    }
}

//   if (s.length()==1) return s;
//         char ch [] = s.toCharArray();
//         int minStart = 0,maxEnd = 0, longest = Integer.MIN_VALUE;
//         for(int i=0;i<ch.length;i++){
//             int left = i, right = ch.length-1;
//             int start = -1,end=-1;
//             int flag=0;
//             while(left<=right){
//                 if(left==i && ch[left]==ch[right]){
//                     start = left;
//                     end = right;
//                     left++;
//                     right--;
//                 }
//                 else if(left>i && ch[left]!=ch[right]) {
//                     flag = 1;
//                     left = i;
//                     right--;
//                 }
//                 else if (left>i && ch[left]==ch[right]) {
//                     left++;
//                     right--;
//                 }
//                 else right--;
//             }
//             // broke after the cross and this is the longest string palindrome
//             if(flag!=1 && start!=-1 && end!=-1 && (end-start+1)>longest){
//                 minStart = start;
//                 maxEnd = end;
//                 longest = end-start+1;
//             }
//         }
