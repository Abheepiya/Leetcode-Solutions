class Solution {
     public static boolean containsMapWithGreaterEqualValues(Map<Character, Integer> mp1, Map<Character, Integer> mp2){
        // Iterate over the entries of mp2
        for (Map.Entry<Character, Integer> entry : mp2.entrySet()) {
            Character key = entry.getKey();
            Integer value = entry.getValue();
            
            // Check if mp1 contains the key and its value is greater than or equal to the value in mp2
            if (!mp1.containsKey(key) || mp1.get(key) < value) {
                return false;  // Return false if the condition is not met
            }
        }
        return true;  // All conditions satisfied, return true
    }

    public String minWindow(String s, String t) {
         if (s == null || s.length() == 0 || t == null || t.length() == 0) {
            return "";
        }
        
        HashMap <Character,Integer> targetMap = new HashMap<>();
        for(char c : t.toCharArray()){
            targetMap.put(c,targetMap.getOrDefault(c,0)+1);
        }
        // Brute : O(n^3)
        /*
        int left = -1, right = -1, min = Integer.MAX_VALUE;
        // brute check each substring
        for(int i=0;i<s.length();i++){
            HashMap<Character,Integer> map = new HashMap<>();
            for(int j=i;j<s.length();j++){
                map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
                // if both contains those keys
                // freq of t matters not s 
                if(containsMapWithGreaterEqualValues(map,targetMap)){
                    if(j-i+1<min){
                        min = j-i+1;
                        left = i;
                        right =  j;
                        break;
                    }
                }
            }
        }
        return (left!=-1&&right!=-1)? s.substring(left,right+1) : "";
    `*/
        
     int left = 0, right = 0, minLength = Integer.MAX_VALUE, minLeft =-1;
     int validCharacter = 0;
     /*
     HashMap<Character, Integer> windowMap = new HashMap<>();
     
     while(right<s.length()){
        char rightChar = s.charAt(right);
        windowMap.put(rightChar,windowMap.getOrDefault(rightChar,0)+1);

        // if the freq of s char is atleast equal to freq of char in t
        if(targetMap.containsKey(rightChar) && windowMap.get(rightChar).equals(targetMap.get(rightChar))){
            validCharacter++;
        }

        while (validCharacter == targetMap.size() && left<=right){
            // still valid check length
            if(right-left+1 < minLength){
                minLength = right-left+1;
                minLeft = left;
            }

            char leftChar = s.charAt(left);
            
            windowMap.put(leftChar, windowMap.get(leftChar) - 1);

            // after removing check if it is valid?
            if(targetMap.containsKey(leftChar) && windowMap.get(leftChar) < targetMap.get(leftChar)) 
                validCharacter--;

            // remove if it is not there now
            if(windowMap.get(leftChar) == 0) 
                windowMap.remove(leftChar);

            left ++;

        }
        right++;
     }

    */

     // another method : 
     
     /*
        - use single map, intialize first with t's map
        - on iteration through s, update map
        - if the map contains the present rightChar then
            - if the value of it is +ve i.e > 0 then validCharacter++;
            - also negate the map value if not
        - if the map doesnt contains rightChar then add it with -ve count or can skip as well
        - if validCharacter == the size of t then, decrease the length
            - here instead of reducing map count increase it
            - if the count for any item in map becomes >0 validCharacter--;
     */
     while (right < s.length()) {
            char rightChar = s.charAt(right);
            
            // Step 2: Process rightChar
            if (targetMap.containsKey(rightChar)) {
                if (targetMap.get(rightChar) > 0) { 
                    validCharacter++;  // A required character is matched
                }
                targetMap.put(rightChar, targetMap.get(rightChar) - 1);
            }

            // Step 3: Once all characters are matched, shrink the window
            while (validCharacter == t.length()) {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    minLeft = left;
                }

                char leftChar = s.charAt(left);
                
                if (targetMap.containsKey(leftChar)) {
                    targetMap.put(leftChar, targetMap.get(leftChar) + 1);
                    if (targetMap.get(leftChar) > 0) {
                        validCharacter--;  // A required character is lost
                    }
                }
                left++;
            }

            right++;
        }
         return (minLeft!=-1)? s.substring(minLeft,minLeft+minLength) : "";
    }
}
