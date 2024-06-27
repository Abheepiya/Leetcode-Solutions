class Solution {
    public static int partition(int nums[],int left,int right){
        int pivot=nums[left];
        int i=left+1,j=right;
        while(i<=j){
            while(i<=right&&nums[i]<=pivot)i++;
            while(j>=left&&nums[j]>pivot)j--;
            if(i<j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            }
        }
        int temp=nums[j];
            nums[j]=nums[left];
            nums[left]=temp;
            return j;
    }
    public static void quicksort(int nums[],int left,int right){
        if(left>=right) return;//only one element or when the index crosses
        int split=partition(nums,left,right);
        quicksort(nums,left,split-1);
        quicksort(nums,split+1,right);
    }
    public void sortColors(int[] nums) {
        //quick sort
        quicksort(nums,0,nums.length-1);
    }
}
