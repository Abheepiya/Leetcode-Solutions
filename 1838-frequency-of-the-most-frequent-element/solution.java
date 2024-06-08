class Solution {
        //binary search and visualize a box
         public static int bSearch(int sum[],int targetIndex,int k,int nums[]){
            int low =0,high=targetIndex,presentMid=0;
            while(low<=high){
            int mid=low+(high-low)/2;
            //how many number in that box/window
            //target index is fixed rather than high so use targetIndex
            int elements=targetIndex-mid+1;
            // to get value of the target element in every element in box it takes operations
            int target=nums[targetIndex];
            //total sum if they are equal to window element
            int windowSum=elements*target;
            //present sum
            int actualSum=sum[targetIndex]-sum[mid]+nums[mid];
            //to achieve the desired target in all element it takes this many operations
            int operations=windowSum-actualSum;
            //main intention is to move mid!!
            if(operations>k){
                //mid will move towards the targetIndex
                low=mid+1;
            }
            else{
                //present left end point 
                presentMid=mid;
                //mid moves away from target making box big 
                high=mid-1;
            }
            }
            //freq is including target so +1 elements
            return targetIndex-presentMid+1;
        }
    public int maxFrequency(int[] nums, int k) {
        int max=0,freq=0;
        int sum[]=new int[nums.length];
        //sort to have order 
        Arrays.sort(nums);
         sum[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            //sum of present and prev element
            sum[i]=sum[i-1]+nums[i];
        }
        for(int targetIndex=0;targetIndex<nums.length;targetIndex++){
            freq=bSearch(sum,targetIndex,k,nums);
            if(freq>max)
            max=freq;
        }
        return max;
    }
}
