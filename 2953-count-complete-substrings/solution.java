class Solution {
   private int solve(int s, int e, String word, int k) {

    int ans = 0;

    for (int size = 1; size <= 26; size++) {

        int windowSize = size * k;

        if (windowSize > e - s + 1) break;

        int i = s, j = s;
        int count = 0;

        HashMap<Character, Integer> m = new HashMap<>();

        while (j <= e) {
            char c = word.charAt(j);
            // 1. Add current character to map
            // 2. Update count
            // Add character
            int prev = m.getOrDefault(c, 0);

            if (prev == k) count--;

            m.put(c, prev + 1);

            if (prev + 1 == k) count++;

            // end char of the substring
            if (j - i + 1 == windowSize) {

                // 3. Check if count == size
                // 4. Update ans
                if(count == size){
                    ans++;
                }

                // 5. Remove leftmost character
                char left = word.charAt(i);
                int freq = m.get(left);
                // 6. Update count
                if (freq == k) count--;

                if (freq - 1 == k) count++;

                 if (freq == 1) {
                    m.remove(left);
                } else {
                    m.put(left, freq - 1);
                }

                i++;
            }

            j++;
        }
    }

    return ans;
}
    public int countCompleteSubstrings(String word, int k) {
        // 3 3 substring
        // cant use 2 loops ig
        // in that substring of 3 at most char k times a letter should be repeated
        int count = 0;
       
        // divider for the second condition 
        int last = 0;
        for(int i=0;i<word.length()-1;i++){
            //adj side
            if(Math.abs(word.charAt(i) - word.charAt(i+1)) > 2){
                count += solve(last,i,word,k);
                last = i+1;
            }
        }
        count += solve(last,word.length()-1,word,k);

        return count;
    }
}

 // int l = 0;
        // the r can go till r - l == 2 then should do l++ and remove the other shits form map

        // int n = word.length();
        // for (int i=0;i<n;i++){
        //     HashMap<Character, int[]> m = new HashMap<>();

        //     for (int j=i;j<n;j++){
        //         char c = word.charAt(j);

        //         if(!m.containsKey(c)){
        //              m.put(c, new int[]{j,0});
        //              continue;
        //         }

        //     //    if(!m.isEmpty() && ((j-m.get(c)[0])<=2)){
        //     //         m.put(c, m.get(c)[0] = j, m.get(c)[1]+1);
        //     //         count++;
        //     //    }
        //         if (j - m.get(c)[0] <= 2) {
        //             m.get(c)[0] = j;
        //             m.get(c)[1]++;
                    
        //         }
        //         if(m.get(c)[1] == k) count++;
        //     }
        // }

        // return count;
        // while(r<word.length()){
        //     if(r-l>2){
        //         l=r;
        //         map.clear();
        //     }
        //     char c = word.charAt(r);
        //     map.put(c, getOrDefault(c,0)+1);
        //     // check through whole map for any match to k
        //     for(Map.Entry<Character, Integer> entry = m.entrySet()){
        //         if
        //     } 
        // }

        // int total = 0;
        // for (int i=0;i<word.length();i++){
        //     int count = 0;
        //     int l = i;
        //     for(int j=i+1;j<word.length();j++){
        //         char c1 = word.charAt(i);
        //         char c2 = word.charAt(j);
        //         if(j-l>2 && count ==0) break;
        //         if(c1==c2) {
        //             count++;
        //             l = j;
        //         }
        //         if(count == k) break;
        //     }
        //     if(count==k) total++;
        // }
        // return total;


//  private int solve(int s, int e, String word, int k){
//         // window
//         int i = 0, j = 0;
//         int count = 0;
//         int size = 1;

//         // check for all possiblity of window size size of map 1 -> size of map * k <= e - s + 1
//         // if cross window size i--;
//         HashMap<Character, Integer> m = new HashMap<>();
//         while(i<=e && j<=e){
//             char c = word.charAt(j);
//             m.put(c, m.getOrDefault(c,0)+1);

//             // for every map entry this should be correct
//             if(m.size() == size && size*k<=e-s+1) count++;

//             // reduce the size of the window when it is not correct window size like 1 for all -> 2 in map
//             // in window reduction case
//             if(size*k>e-s+1){
//                 m.put(c, m.get(c)-1);
//                 if(m.get(c) == 0)m.remove(c);
//                 i++;
//             }


//             if(i==word.length()){
//                 size++;
//                 i = s;
//                 j=s;
//             }
//             j++;
//         }
//     }
