class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        // outer for min number of days
        // check whole array loop
        // inner loop to check the adj till the k
        // hashmap to check whether the sequence is taken? // not distinct
        // if it is not less than the "i outer loop" make this 
        // to skip
        long val = (long) m * k;
        if (val > bloomDay.length) return -1; 
        int min= Integer.MAX_VALUE,max = Integer.MIN_VALUE;
        for(int day : bloomDay){
            max=Math.max(max,day);
            min = Math.min(min,day);
        }

        // min days
        // for(int minDay= min;minDay<=max;minDay++){
        //     // count and reset on chain break with till now count
        //      int count = 0,numberOfBocFormed = 0;
        //     for(int index =0 ;index<bloomDay.length;index++){
        //         if(bloomDay[index]<=minDay)
        //             count ++;
        //         else{
        //            numberOfBocFormed+= (count / k);
        //            count = 0;
        //         }
        //     }
        //     numberOfBocFormed+= (count / k);
        //     if(numberOfBocFormed >= m)// mistake
        //     return minDay;
        // }

        int low=min,high=max;
         while(low<=high){
            int mid = low + (high-low)/2;
            // count and reset on chain break with till now count
            int count = 0,numberOfBocFormed = 0;
            for(int index =0 ;index<bloomDay.length;index++){
                if(bloomDay[index]<=mid)
                    count ++;
                else{
                   numberOfBocFormed+= (count / k);
                   count = 0;
                }
            }
            numberOfBocFormed+= (count / k);
            if(numberOfBocFormed >= m)// mistake
            high = mid - 1;
            else
            low = mid + 1;// more days are required
        }
        return low;
    }
}
