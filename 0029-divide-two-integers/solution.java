class Solution {
    public int divide(int dividend, int divisor) {
        // find the number of times the divided is divisible by divisor
        // minus it by divided if ==0 then break else again find number of times the leftout divided is divisible by divisor
        // to do so create a function which takes a number and returns divisor * power of 2 such taht it is <= the number
        // do this until completely divisble -> 0 or the left divided is < divisor
         if (divisor == 0) {
            return Integer.MAX_VALUE;
        }
        if(divisor == dividend) return 1;
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long dividendL = Math.abs((long) dividend);
        long divisorL = Math.abs((long) divisor);
        int result = 0;
        while (dividendL >= divisorL) {
            int power = powerOf2Divisible(dividendL, divisorL);
            result += 1 << power;
            dividendL -= divisorL << power;
        }
        if ((dividend < 0) ^ (divisor < 0)) {
            result = -result;
        }
        return result;
    }
    private static int powerOf2Divisible(long n, long divisor) {
    long res = divisor;
    int power = 0;
    while ((res << 1) <= n) {
        res <<= 1;
        power++;
    }
    return power;
}
}
/*
// boundary 
        // Edge case for overflow
        if (dividend == Integer.MIN_VALUE && divisor == -1)
            return Integer.MAX_VALUE;

        // Sign of the result
        boolean neg = (dividend < 0) ^ (divisor < 0);

        // Convert both to positive (long to handle overflow)
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        int temp = dividend;
        int result = 0;
        while(temp>=dvd){
            int q = powerOf2Divisible(temp,dvs);
            result += q;
            temp -= q;
        }
        return neg?-result:result;
    }
    private static int powerOf2Divisible(int n,long divisor){
        int x = 0;res = divisor;
        while(res>=divisor){
            res = divisor <<x;
            x++;
        }
        return res;
    }*/
