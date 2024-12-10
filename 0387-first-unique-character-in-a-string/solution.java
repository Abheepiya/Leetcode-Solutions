class Solution {
    static class Pair{
        int index;
        int count;
        Pair(int index,int count){
            this.index=index;
            this.count=count;
        }
    }
    public int firstUniqChar(String s) {
        if(s.length()==1) return 0;
    //     HashSet<Character> set = new HashSet<>();

    //    for(int i=0;i<s.length()-1;i++){
    //     char c = s.charAt(i);
    //     int j=i+1;
    //     for(;j<s.length();j++){
    //         char check = s.charAt(j);
    //         if(check==c) break;
    //     }
    //     if(j==s.length()&&!set.contains(c)) return i;
    //     set.add(c);
    //    }
    //    if(!set.contains(s.charAt(s.length()-1))) return s.length()-1;

    //  HashMap<Character,Pair> map = new HashMap<>();
    //     for(int i=0;i<s.length();i++){
    //         char c = s.charAt(i);
    //         if(map.containsKey(c)){
    //             // increase the count
    //             Pair p = map.get(c);
    //             p.count++;
    //         }else{
    //             map.put(c,new Pair(i,1));
    //         }
    //     }
    //     int minIndex = Integer.MAX_VALUE;
    //     for(Map.Entry<Character,Pair> entry:map.entrySet()){
    //         if(entry.getValue().count==1){
    //             minIndex = Math.min(minIndex,entry.getValue().index);
    //         }
    //     }
    //    return minIndex==Integer.MAX_VALUE?-1:minIndex;

    int[] freq = new int[26]; 

    for (int i = 0; i < s.length(); i++) {
        freq[s.charAt(i) - 'a']++;
    }

    for (int i = 0; i < s.length(); i++) {
        if (freq[s.charAt(i) - 'a'] == 1) {
            return i;
        }
    }

    return -1; 
    }
}
