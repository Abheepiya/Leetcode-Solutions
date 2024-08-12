class Solution {
    public int numberOfSteps(int num) {
        int count=0;
        // while(num!=0){
        //     if(num%2==0){
        //         num=num/2;
        //         count++;
        //     }
        //     else{
        //         num--;
        //         count++;
        //     }
        // }

        //bit manipulation 
        // right shift means you are removing one multiplication of 2 per digit so essentially means division by 2
        //to check number is even or odd check the lsb if lsb=0 then even else odd
        //to check bit value at lsb do &1 returns 1 if both are one else 0 
        while(num!=0){
            num=((num&1)==1)?(num-1):(num>>1);
            count++;
        }
        return count;
    }
}
