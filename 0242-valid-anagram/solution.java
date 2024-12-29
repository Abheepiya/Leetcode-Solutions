class Solution {
    private static String sortString(String str){
        char ch[]= str.toCharArray();
        Arrays.sort(ch);
        return new String(ch);
    }
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        // HashMap<Character,Integer> chars = new HashMap<>();
        // for(int i=0;i<s.length();i++){
        //     chars.put(s.charAt(i),chars.getOrDefault(s.charAt(i),0)+1);
        // }
        // for(int i=0;i<t.length();i++){
        //     char c = t.charAt(i);
        //     if(chars.containsKey(c)){
        //         int currentCount = chars.get(c);
        //         if(currentCount!=1) chars.put(c,currentCount-1);
        //         else chars.remove(c);
        //     }
        //     else return false;
        // }

        // String s1 = sortString(s);
        // String s2 = sortString(t);
        // for(int i=0;i<s.length();i++){
        //     if(s1.charAt(i)!=s2.charAt(i)) return false;
        // }

        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i) - 'a']++;
        }
         for(int i=0;i<t.length();i++){
            freq[t.charAt(i) - 'a']--;
        }
         for(int i=0;i<26;i++){
            if(freq[i]!=0) return false;
        }
        return true;

    }
}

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
