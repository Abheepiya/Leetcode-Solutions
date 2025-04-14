class Solution {
    public int candy(int[] ratings) {
        // 2 direction means come from both ends
        // once left to right then right to left
        int n = ratings.length;
        /*
        int candy[] = new int[n];
        Arrays.fill(candy,1);
        //left only
        for(int i=1;i<n;i++){
            if(ratings[i]>ratings[i-1])
                candy[i] = candy[i-1]+1;
        }
        for(int i=n-2;i>=0;i--){
            if(ratings[i]>ratings[i+1])
                candy[i] = Math.max(candy[i],candy[i+1]+1);
        }
        int totalCandy = 0;
        for(int c: candy) totalCandy+=c;
        return totalCandy;
        */
        int sum = n; // each gets one candy
        int i = 1;
        while(i<n){
            if(ratings[i] == ratings[i-1]){
                i++;
                continue;
            }
            int up = 0;
            while(i<n && ratings[i]>ratings[i-1]){
                up++;
                sum+=up;
                i++;
            }
            int down = 0;
            while(i<n && ratings[i]<ratings[i-1]){
                down++;
                sum+=down;
                i++;
            }
            sum-=Math.min(up,down);
        }
        return sum;
    }
}
/*
  int sum1 = 0, sum2 =0;
        int prevFront = 0,prevCandyFront=0;
        int prevBack = 0,prevCandyBack=0;
       

        for(int i=0;i<ratings.length;i++){
            int temp1 = sum1;
            int temp2 = sum2;
            if(prevFront<ratings[i]) 
                sum1+=prevCandyFront+1;
            else
                sum1++;
            list.add(i,Math.max(list.get(i),sum1));
            if(prevBack<ratings[ratings.length-1-i])
                sum2+=prevCandyBack+1;
            else
                sum2++;
            list.add(ratings.length-1-i,Math.max(list.get(ratings.length-1-i),sum2));
            prevFront = ratings[i];
            prevCandyFront = sum1-temp1;
            prevBack = ratings[ratings.length-1-i];
            prevCandyBack = sum2-temp2;
            
        }
        int sum=0;
        for(int i=0;i<list.size();i++){
            sum+=list.get(i);
        }
        return sum;*/
