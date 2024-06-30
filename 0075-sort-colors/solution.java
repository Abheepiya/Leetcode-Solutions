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

       //better
    //    int count0=0,count1=0,count2=0;
    //    for(int i=0;i<nums.length;i++){
    //     if(nums[i]==0) count0++;
    //     else if(nums[i]==1) count1++;
    //     else count2++;
    //    }
    //    for(int i=0;i<count0;i++) nums[i]=0;
    //    for(int i=count0;i<count1+count0;i++) nums[i]=1;
    //    for(int i=count1+count0;i<nums.length;i++) nums[i]=2;
    //     while(count<count1){ 
    //     nums[j]=1; 
    //     j++;
    //     count++;
    //   }
    //   count=0;
    //   while(count<count2){ 
    //     nums[j]=2;   
    //  j++;
    //     count++;
    //   }
       
       //optimal : dutch national flag algo
        int low=0,mid=0,high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){ //low is starting index of list of elements 1
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;//now the starting index of elements with 1 is next bez at low its 0
                mid++;//bez now mid contains 1 bez of low is index of element 1
            }
            else if(nums[mid]==1) mid++; //becauuse till mid-1 it should be 1
            else if(nums[mid]==2){
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;// high+1 is start index of element filled wuth 2 now even high has 2 so
                //mid is still unsorted as high was unsorted so no change to mid
            }
        }
    }
}
