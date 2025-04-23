class Solution {
    private static boolean isPrime(int n){
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        } 
        return true;
    }
    public int countPrimes(int n) {
        if(n<=2) return 0;
        int count = 0;
        // for(int i=2;i<n;i++){
        //     if(isPrime(i)){
        //         count++;
        //     }
        // }
        boolean isPrime [] = new boolean[n];

        // from 0 to n
        isPrime[0] = isPrime[1] = false;
        for(int i=2;i<n;i++){
            isPrime[i] = true;
        }

        // from 2 to n for each prime, makes it multiples non prime
        // till n is not needed since the inner loop runs in twice speed i*i(2nd half)
        for(int i=2;i*i<n;i++){ 
            // no need to start from 2*i since it will be considered in prev i's
            if(isPrime[i])
            for(int j = i*i; j < n; j+=i){
                isPrime[j] = false;
            }
        }

        // count primes
        for(boolean prime: isPrime){
            if(prime) count++;
        }
        return count;
    }
}
