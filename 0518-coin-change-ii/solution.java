class Solution {
    public int change(int amount, int[] coins) {
         int dp[][] = new int[coins.length+1][amount+1];
        
        // if sum 0 we can achieve that by no coins, i.e we can achieve it by 0 coins so count++
        for(int i=0;i<=coins.length;i++){
            dp[i][0] = 1;
        }
        for(int i=1;i<=coins.length;i++){
            for(int j=0;j<=amount;j++){
                // exclude
                dp[i][j] = dp[i-1][j];
                // include
                // if amount is small than the current coin denomination cannot take it so
                if(j>=coins[i-1]){
                    dp[i][j] += dp[i][j-coins[i-1]];
                }
            }
        }
        return dp[coins.length][amount];
    }
}
