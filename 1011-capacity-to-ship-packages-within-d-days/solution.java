class Solution {
    public int shipWithinDays(int[] weights, int days) {
       // if more days break
       // if weight exceeds minus the days and reset min weight sum of that day, assign the current day wght to continue
       // if sum is equal to the total sum, day is utilized less or full return that weight
       int total=0,max=Integer.MIN_VALUE;
       for(int w:weights){
        max = Math.max(max,w);
        total+=w;
       }
       // weight / capacity
    //    for(int i=max;i<=total;i++){
    //     int temp=0,day=days,j=0;
    //     while(j<weights.length && day!=0){
    //         temp+=weights[j];
    //         if(temp>i){
    //             temp=0;
    //             j--;
    //             day--;
    //         }
    //         j++;
    //     }
    //     if(day!=0)return i;
    //    }
    int low=max,high=total;
      while(low<=high){
        int mid = low+(high-low)/2;
        int temp=0,day=1,j=0;
        while(j<weights.length){
            temp+=weights[j];
            if(temp>mid){
                temp=0;
                j--;
                day++;
            }
            j++;
        }
        if(day<=days){ 

            high=mid-1;
        }
        else low = mid+1;
       }
       return low;
    }
}
