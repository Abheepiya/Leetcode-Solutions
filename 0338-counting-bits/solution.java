class Solution {
    private static int countBit(int n){
        int count = 0;
        while(n!=0){
            // if the number is odd it has one atleast once
            System.out.println(n);
            count += n&1;
            // divide by 2 in a sense remove one 2 i.e >>
            n = n>>1;
        }
        return count;
    }
    public int[] countBits(int n) {
        int [] res = new int[n+1];
        res[0] = 0;
        // for(int i=1;i<=n;i++){
        //     res[i] = countBit(i);
        // }
        for(int i=1;i<=n;i++){
            // if completely divisible
            if(i%2==0)
                res[i] = res[i/2];
            else
                res[i] = res[i/2] + 1;
        }
        return res;
    }
}
