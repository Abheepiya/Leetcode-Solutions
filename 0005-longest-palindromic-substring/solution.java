class Solution {
    public String longestPalindrome(String s) {
        // loop through all string char
        // inside thathave 2 pointers
        // low = i th char, high to last char in string
        // if low and high match move low and high pointer inwords until they dont cross
        // start = low, end = high at this point
        // when low!=i found someone from right and present low!=high then break;
        //if low!=high bring high -- 

        if (s.length()<=1) return s;
        
        char ch [] = s.toCharArray();
        int minStart = 0,maxEnd = 0, longest = 0,n=ch.length;
        for(int i=0;i<ch.length;i++){
            int left = i, right = ch.length-1;
            int start = -1,end=-1;
            int count=0;
            while(left<=right){
                if(ch[left]==ch[right]){
                    if(left==i)
                    {start = left;
                    end = right;}
                    left++;
                    right--;
                }
                else if(ch[left]!=ch[right]) {
                    count++;
                    right = n-1-count;
                    start = -1;
                    end=-1;
                    left = i;
                }
            }
            // broke after the cross and this is the longest string palindrome
            if(start!=-1 && end!=-1 && (end-start+1)>longest){
                minStart = start;
                maxEnd = end;
                longest = end-start+1;
            }
        }
        return s.substring(minStart,maxEnd+1);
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
