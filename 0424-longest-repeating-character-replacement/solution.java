// class Solution {
//     // public int characterReplacement(String s, int k) {
//     //     if(s.length()==1) return 1;

//     //     int maxLen=0;
//     //     int left=0,right=0;
//     //     int esc = k;
//     //     char prev ;
//     //     while(left<=right && right<s.length()){
//     //        prev = s.charAt(left);
//     //        char c = s.charAt(right);
//     //        if(c!=prev && esc>0) esc--;
//     //         while(esc<0){
//     //             if(s.charAt(left)==c) esc++;
//     //             left++;
//     //         }
//     //         maxLen = Math.max(maxLen,right-left+1);
//     //        right++;
//     //     }
//     //     return maxLen;
//     // }
// }

class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26]; // Array to store frequency of each character
        int maxFreq = 0; // Maximum frequency of any character in the current window
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq[c - 'A']++;
            maxFreq = Math.max(maxFreq, freq[c - 'A']);

            // If the remaining characters in the window exceed k, shrink the window
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // Update the maximum length of a valid window
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}


