class Solution {
    public static void merge(int arr[],int low,int middle,int high){
        int l=low;
        int r=middle+1;
        ArrayList <Integer> temp=new ArrayList<>();
        while(l<=middle&&r<=high){
            if(arr[l]<arr[r]){
                temp.add(arr[l]);
                l++;
            }
            else{
                temp.add(arr[r]);
                r++;
            }
        }
        while(l<=middle){
            temp.add(arr[l]);
                l++;
        }
        while(r<=high){
            temp.add(arr[r]);
                r++;
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp.get(i-low);
        }
    }
    public static void mergeSort(int arr[],int start,int end){
        if(start>=end) return; //only one element
        int middle =(start+end)/2;
        mergeSort(arr,start,middle);
        mergeSort(arr,middle+1,end);
        merge(arr,start,middle,end);
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        return nums;
    }
}
