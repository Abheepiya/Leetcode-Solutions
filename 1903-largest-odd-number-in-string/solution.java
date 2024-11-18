class Solution {
    public String largestOddNumber(String num) {
        // StringBuilder ans = new StringBuilder();
        // int tillIndex = -1;
        // for(int i=0;i<num.length();i++){
        //     int n = (int)num.charAt(i);
        //     // odd last letter
        //     if(n%2!=0){
        //         tillIndex = i;
        //     }
        // }
        // if(tillIndex == -1) return "";
        // if(tillIndex == num.length()-1) return num;
        // for(int i =0;i<=tillIndex;i++){
        //     ans.append(num.charAt(i));
        // }
        // return ans.toString();

        for(int i = num.length()-1;i>=0;i--){
            int n = (int) num.charAt(i);
            if(n%2!=0) return num.substring(0,i+1);
        }
        return "";
    }
}
