class Solution {
    public int maxProfit(int[] prices) {
       int max=0;
    //    for(int buy=0;buy<prices.length;buy++){
    //     for(int sel=buy+1;sel<prices.length;sel++){
    //         if(prices[sel]-prices[buy]>max)
    //         max=prices[sel]-prices[buy];
    //     }
    //    }

    //    return (max>0)?max:0;
  int buy=prices[0],sel=0,profit=0;
  /*  for(int i=1;i<prices.length;i++){
        if(prices[i]<buy){
            buy=prices[i];//buy the item not yet sell
        }
        // else if(prices[i]>sel)
        // sel=prices[i];//buy
        else{
            //then sel
            int profit=prices[i]-buy;
            max=Math.max(profit,max);
        }
    }
    */
    int min=prices[0];
    for(int i=1;i<prices.length;i++){
       profit=prices[i]-min;
        max=Math.max(profit,max);
        min=Math.min(min,prices[i]);//find the min
    }
    return max;
    }
}
