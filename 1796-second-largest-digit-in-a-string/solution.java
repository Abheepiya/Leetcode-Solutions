import java.util.*;
class Solution {
    public int secondHighest(String s) {
        /*
        //remove char
        HashSet<Integer> arr = new HashSet<Integer>();
        for(int i=0;i<s.length();i++){
            char digitChar = s.charAt(i);
            if(Character.isDigit(digitChar)) arr.add(Character.getNumericValue(digitChar));
        }
        ArrayList<Integer> list = new ArrayList<>(arr);
        Collections.sort(list);
        // list.sort((a,b) -> b-a);
        //  Collections.sort(list, Collections.reverseOrder());

        // second largest --- > if in asc then from last its one previous
        if(list.size()>=2) return list.get(list.size()-2); 
        // if(list.size()>=2) return list.get(1); 
        return -1;
        */
        /*
            - Arrays.sort(arr) → for arrays.
            - Collections.sort(list) → for lists.
            - list.sort(comparator) → directly sorts a List.
        */

        // can do second largest
        int largest = -1;
        int second_largest = -1;

        for (char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int n = c - '0';
                if (n > largest){
                    second_largest = largest;
                    largest = n;
                } else if (n < largest && n > second_largest){
                    second_largest = n;
                }
            }
        }
        return second_largest;
    }
}
