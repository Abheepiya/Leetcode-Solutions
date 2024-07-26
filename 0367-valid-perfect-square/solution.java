class Solution {
    public boolean isPerfectSquare(int num) {
        if(num==1) return true;
        // for(long i=0;i<=num/2;i++){
        //     if(i*i==num) return true;
        // }
        long low=1,high=num/2;
        while(low<=high){
           long mid=low+(high-low)/2;//low+high/2
           if(mid*mid==num) return true;
           else if(mid*mid<num){
            low=mid+1;
           }
           else
           high=mid-1;
        }
        return false;
    }
}
