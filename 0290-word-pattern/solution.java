class Solution {
    public boolean wordPattern(String pattern, String s) {
        // map the words
        // do string put to map with the pointer to the patern

        int index = 0;
        HashMap<Character,String> map = new HashMap<>();
	    // HashMap<String,Character> reverseMap = new HashMap<>();
        HashSet<String> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            StringBuilder str = new StringBuilder();
            while(i<s.length() && s.charAt(i)!=' '){
                str.append(s.charAt(i));
                i++;
            }
            if(index>=pattern.length()) return false;
            // if((map.containsKey(pattern.charAt(index)) && !map.get(pattern.charAt(index)).equals(str.toString())) || 
            // (reverseMap.containsKey(str.toString()) && !reverseMap.get(str.toString()).equals(pattern.charAt(index))))
             if(map.containsKey(pattern.charAt(index)) && !map.get(pattern.charAt(index)).equals(str.toString()))
                return false;

            // else if(!map.containsKey(pattern.charAt(index)) && !reverseMap.containsKey(str.toString())){
            else if(!map.containsKey(pattern.charAt(index))){
                if(!set.contains(str.toString())){
                    map.put(pattern.charAt(index),str.toString());
		        // reverseMap.put(str.toString(),pattern.charAt(index));
                set.add(str.toString());
                } else return false;

            }
            index++;
        }

        return index<pattern.length()?false:true;
    }
}
