class Solution {
    static int match(String s,String p){
        int a,b,c;
        for(int i=0;i<=s.length()-p.length();i++){
            a=i;
            for(b=0;b<p.length();b++){
                if(s.charAt(a)==p.charAt(b)){
                    
                    a++;
                }
                else{
                    break;
                }
            }
            if(b==p.length()){
                return i;
            }
        }
        return -1;
    }
    public int strStr(String haystack, String needle) {
        if(haystack.length()<needle.length()){
            return -1;
        }
        else{
            return match(haystack,needle);
        }
    }
}
