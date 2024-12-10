class Solution {
    class Pair{
        int index;
        int count;
        Pair(int index,int count){
            this.index=index;
            this.count=count;
        }
    }
    public int firstUniqChar(String s) {
        if(s.length()==1) return 0;
        HashSet<Character> set = new HashSet<>();

       for(int i=0;i<s.length()-1;i++){
        char c = s.charAt(i);
        int j=i+1;
        for(;j<s.length();j++){
            char check = s.charAt(j);
            if(check==c) break;
        }
        if(j==s.length()&&!set.contains(c)) return i;
        set.add(c);
       }
       if(!set.contains(s.charAt(s.length()-1))) return s.length()-1;
       return -1;
    }
}
