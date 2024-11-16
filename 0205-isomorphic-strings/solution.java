class Solution {
    public boolean isIsomorphic(String s, String t) {
    if(s.length()!=t.length())return false;
    // int cs=1,ct=1;
    // for(int i=1;i<s.length();i++){
    //     if(s.charAt(i)==s.charAt(i-1)) cs++;
    //     else cs=1;
    //     if(t.charAt(i)==t.charAt(i-1)) ct++;
    //     else ct=1;
    //     if(cs!=ct) return false;

    // }
    // HashMap <Character,Integer> smap = new HashMap<>(); 
    // HashMap <Character,Integer> tmap = new HashMap<>(); 
    // for(int i=0;i<s.length();i++){
    //     smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
    //     tmap.put(t.charAt(i),tmap.getOrDefault(t.charAt(i),0)+1);
    // }
    // for(Map.Entry<Character,Integer> entry : tmap.entrySet()){
    //     int valT = entry.getValue();
    //     boolean found = false;
    //     Iterator<Map.Entry<Character,Integer>> iterator = smap.entrySet().iterator();
    //     while(iterator.hasNext()){
    //         Map.Entry<Character, Integer> check = iterator.next();
    //         int valS = check.getValue();
    //         if(valS==valT) {
    //             found = true;
    //             iterator.remove();
    //             break;
    //         }
    //     }
    //     if(!found) return false;
    // }
    // return true;
     HashMap<Character, Character> mapST = new HashMap<>();
     HashMap<Character, Character> mapTS = new HashMap<>();
     for(int i=0;i<s.length();i++){
        // per char in S map to one char in T and vice versa
        // check both way
        char charS = s.charAt(i);
        char charT = t.charAt(i);
        // if char in S maps to 2 different char in T : false
        if(mapST.containsKey(charS)&&mapST.get(charS)!=charT) return false;
        // if char at T is been mapped by 2 different char in S : false
        if(mapTS.containsKey(charT)&&mapTS.get(charT)!=charS) return false;

        // else map bidirectional
        mapST.put(charS,charT);
        mapTS.put(charT,charS);
     }
     return true;
    }
}
