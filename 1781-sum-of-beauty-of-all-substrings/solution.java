class Solution {
    public int beautySum(String s) {
        // substrings
        // freq of each maxfeq-minfreq
        // n^2works

        // generate all substring : whose beauty is non zero
        // outer loop tillif len is =n <n-2
        // inner loop starts from i+2

        // loop thorught that array and for each string in array have hashmap to find freq add to the sum

        int sum =0;
        ArrayList<String> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            StringBuilder str = new StringBuilder("");
            for(int j=i;j<s.length();j++){
                str.append(s.charAt(j));
                list.add(str.toString());
            }
        }

        for(String st : list){
            int map [] = new int[27];
            for(int i=0;i<st.length();i++){
                // populate map
                map[st.charAt(i)-'a']++;
            }
            int min = Integer.MAX_VALUE,max = Integer.MIN_VALUE;
            for(int j =0;j<map.length;j++){
                if(map[j]!=0)
                min = Math.min(min,map[j]);
                max = Math.max(max,map[j]);
            }
            if(min!=Integer.MAX_VALUE && max!=Integer.MIN_VALUE)
            sum+=(max-min);
        }
        return sum;
    }
}
