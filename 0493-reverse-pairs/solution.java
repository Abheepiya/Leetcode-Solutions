class Solution {
    private static void merge(int arr[],int low,int mid,int high){
        int i=low,j=mid+1,index=0;
        int r[]=new int[high-low+1];

        while(i<=mid&&j<=high){
            if(arr[i]>arr[j]){
                r[index++]=arr[j++];//smallest first
            }
            else{
                r[index++]=arr[i++];
            }
        }
        while(i<=mid){
            r[index++]=arr[i++];
             
        }
        while(j<=high){
            r[index++]=arr[j++];
        }
        
        for(int k=low;k<=high;k++){
            arr[k]=r[k-low];
        }
    }
    private static int reversePairCount(int nums[],int low,int mid,int high){
        int i=low;
        int j=mid+1;
        int count=0;
        while(i<=mid&&j<=high){
            long lhs=(long)nums[i];
            long rhs=(long)nums[j]*2;
            while(lhs>rhs&&j<=high){
            count+=(mid+1)-i;
            j++;
            if(j<=high)
             rhs=(long)nums[j]*2;
            }
            i++;
        }
        return count;
    }
    private static int mergeSort(int arr[],int low,int high){
        int count=0;
        if(low>=high) return count;
        int mid=(low+high)/2;
        count+=mergeSort(arr,low,mid);
        count+=mergeSort(arr,mid+1,high);
        count+=reversePairCount(arr,low,mid,high);
        merge(arr,low,mid,high);
        return count;
    }
    public int reversePairs(int[] nums) {
        int n=nums.length;
        int count=mergeSort(nums,0,n-1);
        //brute
    //    for(int i=0;i<n-1;i++){
    //     for(int j=i+1;j<n;j++){
    //         long lhs=(long)nums[i];
    //         long rhs=(long)nums[j]*2;
    //         if(lhs>rhs) count++;
    //     }
    //    }
       return count;
    }
}
