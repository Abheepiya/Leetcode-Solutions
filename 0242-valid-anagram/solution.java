class Solution {
    public boolean isAnagram(String s, String t) {
        // HashMap<Character,Integer> map1=new HashMap<>();
        // HashMap<Character,Integer> map2=new HashMap<>();
        // if(s.length()!=t.length()) return false;
        // for(int i=0;i<s.length();i++){
        //     map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
        //     map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        // }
       

        // for(Character ch:map1.keySet()){
        //     if(!map2.containsKey(ch)) return false;
        //     else{
        //         if(map1.get(ch)!=map2.get(ch)) return false;
        //     }
        // }
        // return true;
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> chars = new HashMap<>();
        for(int i=0;i<s.length();i++){
            chars.put(s.charAt(i),chars.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            char c = t.charAt(i);
            if(chars.containsKey(c)){
                int currentCount = chars.get(c);
                if(currentCount!=1) chars.put(c,currentCount-1);
                else chars.remove(c);
            }
            else return false;
        }
        return true;
    }
}
