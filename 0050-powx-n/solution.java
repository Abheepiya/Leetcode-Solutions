class Solution {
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
    }
}
