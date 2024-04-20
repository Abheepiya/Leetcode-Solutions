class Solution {
    public int intvalue(char c){
        
        switch(c){
           case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0; 
        }
    }
    //small to big means its a special condition
    //big to small is usual condition
    public int romanToInt(String s) {
        char[] a=s.toCharArray();
       
        int sum=0;
        for(int i=0;i<s.length();i++){
            if(i!=s.length()-1&&intvalue(a[i])<intvalue(a[i+1])){
                 sum-=intvalue(a[i]);
            }
            else{
                sum+=intvalue(a[i]);
            }
        }
        return sum;
    }
}
