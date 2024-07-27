class Solution {
    public int mySqrt(int x) {
       /* 
       // Directly return x if it's 0 or 1, as these are trivial cases
        if (x == 0 || x == 1) return x;

        // Iterate from 1 to x/2, using long to prevent overflow
        for (long i = 1; i <= x / 2; i++) {
            // Check if i*i equals x
            if (i * i == x) return (int) i;
            // Check if i*i is less than x and (i+1)*(i+1) is greater than x
            else if (i * i < x && (i + 1) * (i + 1) > x) return (int) i;
        }
        
        // Return 0 as a fallback, though this should never be reached for valid inputs
        return 0;
        */
        if(x==1||x==0) return x;
       long left=1,right=x/2,result=0;
        while(left<=right){
           long mid=left+(right-left)/2;
            if(mid*mid==x) return (int)mid;
            else if(mid*mid<x) {
                result=mid;
                left=mid+1;
            }
            else right=mid-1;
        }
        return (int)result;
    }
}
