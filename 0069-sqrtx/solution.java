class Solution {
    public int mySqrt(int x) {
        // int result=0;
        if(x==1) return 1;
        for(long i=1;i<=x/2;i++){
            if(i*i==x) return (int)i;
            else if(i*i<x&&(i+1)*(i+1)>x) return (int)i;
        }
        return 0;
    }
}
