class Solution {
    // length - index
    public int numberOfSubstrings(String s) {
        int count = 0;
        // brute
        // for(int i=0;i<s.length();i++){
        //     HashSet<Character> set = new HashSet<>();
        //     for(int j=i;j<s.length();j++){
        //         set.add(s.charAt(j));
        //         if(set.contains('a') && set.contains('b') && set.contains('c')) {
        //             count += s.length() - j;
        //             break;
        //         }
        //     }
        // }

        // worst brute
        // int left = 0, right = 0;
        // HashMap<Character,Integer> map = new HashMap<>();
        // while(left<=right && right<s.length()){
        //     map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
        //     if(map.containsKey('a') && map.containsKey('b') && map.containsKey('c')) {
        //         int tempLeft = left;
        //         HashMap<Character,Integer> tempMap = new HashMap<>(map);

        //         while(tempLeft<right && tempMap.containsKey('a') && tempMap.containsKey('b') && tempMap.containsKey('c'))
        //         {
        //             tempMap.put(s.charAt(tempLeft),tempMap.get(s.charAt(tempLeft))-1);
        //             if(tempMap.get(s.charAt(tempLeft)) == 0) tempMap.remove(s.charAt(tempLeft));
        //             tempLeft++;
        //         }
        //         count += tempLeft - left;
        //     }
        //     right++;
        // }

        // sliding window
        int a =-1,b=-1,c=-1;
        for(int right = 0; right<s.length(); right++){
            char ch = s.charAt(right);
            if(ch=='a') a=right;
            else if(ch=='b') b = right;
            else c = right;

            // if all are present then
            if(a!=-1&&b!=-1&&c!=-1){
                // find starting index from where the valid window starts
                int startIndex = Math.min(a,Math.min(b,c));
                // till that start index, everything was redundant and can be added to the count
                count += startIndex + 1;
            }
        }
        
        return count;
    }
}
