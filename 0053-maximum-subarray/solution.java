class Solution {
    public int maxSubArray(int[] nums) {
        int max=Integer.MIN_VALUE;
        int n=nums.length;
        // for(int i=0;i<n;i++){
        //     int sum=0;
        //     for(int j=i;j<n;j++){
        //         sum+=nums[j];
        //         if(max<sum)
        //          max=sum;
        //     }
        // }

        //optimal
        //if you are finding the sum it would be max with many elements in them iif uu remove it would decrease so consider max sub array!!

int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum>max)
            max=sum;
            //for next iterattion skip this iterattion sum if it causes lesser / negative sum
            if(sum<0)
                sum=0;
            
        }
        return max;
    }
}
