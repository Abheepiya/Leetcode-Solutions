class Solution {
    public String frequencySort(String s) {
        // put in the hashmap
        // takeout values to list sort it in desc order
        // loop through the list while there is still a element in map with given value fetch the key and append to string simultaneously remove that from hashmap
        // return the string

        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }

        ArrayList<Map.Entry<Character,Integer>>  list = new ArrayList<>(map.entrySet());
        list.sort((a,b) -> b.getValue()-a.getValue());

        StringBuilder str = new StringBuilder();
        for(Map.Entry<Character,Integer> entry : list){
        str.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));        
        }
        return str.toString();
    }
}
