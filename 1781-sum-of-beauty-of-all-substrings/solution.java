class Solution {
        // substrings
        // freq of each maxfeq-minfreq
        // n^2works

        // generate all substring : whose beauty is non zero
        // outer loop tillif len is =n <n-2
        // inner loop starts from i+2

        // loop thorught that array and for each string in array have hashmap to find freq add to the sum

      public int beautySum(String s) {
    int sum = 0;
    for (int i = 0; i < s.length(); i++) {
        int[] map = new int[26]; // Frequency map for characters
        int max = 0; // Tracks the max frequency dynamically
        for (int j = i; j < s.length(); j++) {
            char c = s.charAt(j);
            map[c - 'a']++;
            max = Math.max(max, map[c - 'a']); // Update max frequency dynamically

            // Calculate min dynamically
            int min = Integer.MAX_VALUE;
            for (int k = 0; k < 26; k++) {
                if (map[k] > 0) {
                    min = Math.min(min, map[k]);
                }
            }

            // Add the current substring's beauty
            sum += (max - min);
        }
    }
    return sum;
    }
}


//  ArrayList<String> list = new ArrayList<>();
//         for(int i=0;i<s.length();i++){
//             StringBuilder str = new StringBuilder("");
//             for(int j=i;j<s.length();j++){
//                 str.append(s.charAt(j));
//                 list.add(str.toString());
//             }
//         }

//         for(String st : list){
//             int map [] = new int[26];
//             for(int i=0;i<st.length();i++){
//                 // populate map
//                 map[st.charAt(i)-'a']++;
//             }
//             int min = Integer.MAX_VALUE,max = Integer.MIN_VALUE;
//             for(int j =0;j<map.length;j++){
//                 if(map[j]!=0)
//                 min = Math.min(min,map[j]);
//                 max = Math.max(max,map[j]);
//             }
//             if(min!=Integer.MAX_VALUE && max!=Integer.MIN_VALUE)
//             sum+=(max-min);
//         }
