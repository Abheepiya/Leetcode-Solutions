import java.util.*;
class Solution {
    public int secondHighest(String s) {
        //remove char
        HashSet<Integer> arr = new HashSet<Integer>();
        for(int i=0;i<s.length();i++){
            char digitChar = s.charAt(i);
            if(Character.isDigit(digitChar)) arr.add(Character.getNumericValue(digitChar));
        }
        ArrayList<Integer> ar = new ArrayList<>(arr);
        // Collections.sort(ar);
        // Collections.reverseOrder(arr)
        ar.sort((a,b) -> b-a);
        // second largest --- > if in asc then from last its one previous
        // if(ar.size()>=2) return ar.get(ar.size()-2); 
        if(ar.size()>=2) return ar.get(1); 
        return -1;
    }
}
