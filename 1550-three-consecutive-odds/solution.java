class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        // int count=1;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]%2!=0){
        //         while(i+1<arr.length&&arr[i+1]%2!=0){
        //             count++;
        //             i++;
        //         }
        //         if(count>=3) return true;//since atleast 3 consecutive odds
        //         count=1;//if in case the sequence was false and need to check next
        //     }
        // }
        // return false;
        int count=0;
        for(int num:arr){
            if(num%2!=0)
            count++;
            else
            count=0;
            if(count>=3)
            return true;
        }
        return false;
    }
}
