class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        // if(s.length()==1&&goal.length()==1) return s.equals(goal);
        char arr[] = s.toCharArray();
        int n = arr.length;
       
        for(int j=0;j<n;j++){
            char temp = arr[0];
            // Rotate clockwise : 
            // for(int i=0;i<n;i++){
            //     char temp2 = arr[(i+1)%n];
            //     arr[(i+1)%n] = temp;
            //     temp = temp2;
            // }

            // Rotate anti clockwise :
            for(int i=0;i<n-1;i++){
                arr[i] = arr[i+1];
            }
            arr[n-1] = temp;
            String str = new String(arr);
            if(str.equals(goal)) return true;
        }
        return false;
        // String ans = s+s;
        // return ans.contains(goal)?true:false;
    }
}
