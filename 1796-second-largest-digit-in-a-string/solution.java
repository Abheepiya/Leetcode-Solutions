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
        Collections.sort(ar);
        if(ar.size()>=2) return ar.get(ar.size()-2); 
        return -1;
    }
}
