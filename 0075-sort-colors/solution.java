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
       // quicksort(nums,0,nums.length-1);
       int count0=0,count1=0,count2=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]==0) count0++;
        else if(nums[i]==1) count1++;
        else count2++;
       }
       int j=0,count=0;
       for(j=0;j<count0;j++) nums[j]=0;
      while(count<count1){ 
        nums[j]=1; 
        j++;
        count++;
      }
      count=0;
      while(count<count2){ 
        nums[j]=2;   
     j++;
        count++;
      }
       
       
    }
}
