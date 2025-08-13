class Solution {
    private static String sortStr(String s){
        char[] strCharArray = s.toCharArray();
        // sort array in asc
        Arrays.sort(strCharArray);
        // back to string
        return new String(strCharArray);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        // frequency
        List<List<String>> res = new ArrayList<List<String>>();
        HashMap<String, Integer> map = new HashMap<>();
        
        // sort first and check its presense in the map
        for(String str:strs){
            // if the sorted str in the map, then add present str at that index
            String st = sortStr(str);
            if(map.containsKey(st)){
                int index = map.get(st);
                res.get(index).add(str);
            } else {
                // add the new str to the res with size as value
                map.put(st,res.size());
                List<String> list = new ArrayList<>();
                list.add(str);
                res.add(list);
            }
        }
        return res;
    }
}
