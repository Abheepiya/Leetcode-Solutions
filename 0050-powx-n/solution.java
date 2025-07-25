class Solution {
    // private static double helper(double x, long n){
    //         if(n==0) return 1;
    //     if(n==1){
    //         return x;
    //     }
    //     return helper(x,n-1)*x;
    // }
    private static double helper(double x, long n){
        if (n == 0) return 1.0;
        if (n == 1) return x;
        
        // 2^8 -> 2^4 * 2^4 (fast)
        // 2^5 -> 2^2 * 2^2 * 2^1

        double half = helper(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
    public double myPow(double x, int n) {
        // return Math.pow(x,n);

        // if it is negative power, n^-2 = 1/n^2
        // if(n<0){
        //     x = 1/x;
        //     n = -n;
        // }
        
        // double ans = 1;
        // for(int i=0;i<n;i++){
        //     ans*=x;
        // }
        // return ans;
        /*
        long pow = n;
        if (pow < 0) {
            x = 1 / x;
            pow = -pow;
        }

        double result = 1;
        while (pow > 0){
            // if power is odd 
            if((pow&1) == 1){
                result *= x;
            }
            x*=x; 
            pow>>=1; //floor(pow/2)
        }

        return result;
        */
        
        
        long pow = n;
        if(pow<0){
            x=1/x;
            pow = -pow;
        }
        return helper(x,pow);
    }
}
