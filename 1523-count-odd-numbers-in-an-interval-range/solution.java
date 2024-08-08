class Solution {
    public int countOdds(int low, int high) {
/*
        Consider these cases:

        where high = low
        Both high & low are even numbers
        High is odd number
        High is even number
        Both high and low is odd number
*/
        //high is even
       if(high%2==0){
        return (low%2==0)?(high-low)/2:((high-low)/2)+1;
       }
       //high is odd
        else{
            return ((high-low)/2)+1;
        }
        // int count=0;
        // for(int i=low;i<=high;i++){
        //     if(i%2!=0)
        //     count++;
        // }
        // return count;
    }
}
