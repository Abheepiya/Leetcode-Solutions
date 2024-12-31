
/* my intution
class Solution {
    public String frequencySort(String s) {
        // put in the hashmap
        // takeout values to list sort it in desc order
        // loop through the list while there is still a element in map with given value fetch the key and append to string simultaneously remove that from hashmap
        // return the string

        // replace this with array for better sc
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }

        // replace the entries with just character then getvalue from map for better sc
        ArrayList<Map.Entry<Character,Integer>>  list = new ArrayList<>(map.entrySet());
        list.sort((a,b) -> b.getValue()-a.getValue());

        //max heap
        // PriorityQueue<Map.Entry<Character,Integer>> pq = new PriorityQueue<>((a,b)-> b.getValue()-a.getValue());
        // pq.addAll(map.entrySet());

        StringBuilder str = new StringBuilder();
        for(Map.Entry<Character,Integer> entry : list){
        str.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));        
        }
        // while(!pq.isEmpty()){
        //     Map.Entry<Character,Integer> temp = pq.poll();
        //     str.append(String.valueOf(temp.getKey()).repeat(temp.getValue()));
        // }
        return str.toString();
    }
}
*/

//bucket sort
class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        
       // array of array -> bucket usually means
       // each cell can hold n number of items
       // dynamic

       // its an array of type list which stores char per freq
       List<Character> bucket[] = new ArrayList[s.length()+1];

       // you get an value of some key put it in bucket, corresponding freq iterate
       for(Map.Entry<Character,Integer> entry : freqMap.entrySet()){
            int freq = entry.getValue();
            // you have empty array with no list inside
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<Character>();
            }
            bucket[freq].add(entry.getKey());
       }

        // run through the bucket and fill in the final string
        StringBuilder result = new StringBuilder();
        // since bucket is sorted by freq in asc order do it from end
        for(int i=bucket.length-1;i>0;i--){
            // has some element with that freq 
            if(bucket[i]!=null){
                // for all element in list, which is in that index 
                for(char c : bucket[i]){
                    result.append(String.valueOf(c).repeat(i));
                }
            }
        }

        return result.toString();
    }
}


/* Counting
class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];  // Supports ASCII characters
        for (char c : s.toCharArray()) {
            freq[c]++;
        }
        
        List<Character> list = new ArrayList<>();
        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0) {
                list.add((char) i);
            }
        }
        
        list.sort((a, b) -> freq[b] - freq[a]);  // Sort by frequency
        
        StringBuilder result = new StringBuilder();
        for (char c : list) {
            result.append(String.valueOf(c).repeat(freq[c]));
        }
        
        return result.toString();
    }
}
*/
