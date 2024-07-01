class Solution {
    public int coinChange(int[] coins, int amount) {
        //if amount to be given is 0 or less then no coin needed 0
        if(amount<=0)return 0;

        //else if it has certain amount to be given by coins then loop through array , 
        //find min coin needed to get that amount by solving sub problem - with lesser amount than required 
        // find min coin to get sub problem amount and so on
        int dp[]=new int[amount+1];
        dp[0]=0;
        //amount in sub problem
        for(int smallAmount=1;smallAmount<=amount;smallAmount++){
            dp[smallAmount]=Integer.MAX_VALUE;

            //find min coins at each amount by looping through available coins
            for(int coin:coins){
                //dont use greater coin for small amount and left over amount can be fullfilled by coins
                if(coin<=smallAmount&&dp[smallAmount-coin]!=Integer.MAX_VALUE){
                //change min at each iteration based on selection of coin for that amount
                    dp[smallAmount]=Math.min(dp[smallAmount],1+dp[smallAmount-coin]);//present+previous to get that sum
                }
            }
        }
        if(dp[amount]==Integer.MAX_VALUE)
        return -1;
        return dp[amount];
    }
}
