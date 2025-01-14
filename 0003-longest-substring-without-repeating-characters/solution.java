class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==1) return 1;
        HashMap<Character,Integer> map = new HashMap<>();

        // if it is not there increase window size else decrease from left

        int left =0,right = 0,maxLength = 0;
        while(left<s.length()&&right<s.length()&&left<=right){
            while(map.containsKey(s.charAt(right))){
                maxLength = Math.max(maxLength,right-left);
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                if(map.get(s.charAt(left))==0) map.remove(s.charAt(left));
                left++;
            }
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            right++;
            maxLength = Math.max(maxLength,right-left);
        }
        return maxLength;
    }
}
