class Solution {
    private static final int MOD = 1000000007;
    private static long findTotalNum(long base, long exp){
        // find pow
        if(exp == 0) return 1;
        // half it
        long ans = findTotalNum(base,exp/2);
        long result = (ans * ans)  %MOD;

        if(exp%2 != 0){
            result = (result * base) % MOD;
        } 
        return result;
    }

    public int countGoodNumbers(long n) {
        // for each i hve to check is it a good number with those number of digits (n) if yes count++
        // even index: even
        // odd index: prime

        // prime logic
        // just count ->  this is a math problem with similar to arrangement concepts
        // for each place in the given length string what is the 
        // possiblity of coming one even/odd from possible even/odd
        
        // if the length is 5 totally homany odd places * how many possible combi
        // for even * for odd
        long possibleEvenSpaces = (n+1)/2;
        long possibleOddSpaces = n/2;

        // even digits -> 0 2 4 6 8 = 5
        // prime digits -> 2 3 5 7 = 4
        long ans = (findTotalNum(5,possibleEvenSpaces) * findTotalNum(4,possibleOddSpaces)) % MOD;
        return (int) ans;
    }
}
