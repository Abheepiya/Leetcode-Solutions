class Solution {
    static void merge(int arr[],int low,int mid,int high){
        int l=low,r=mid+1;
        ArrayList<Integer> temp=new ArrayList<>();
        while(l<=mid&&r<=high){
            if(arr[l]>arr[r]){
                temp.add(arr[l]);
                l++;
            }
            else if(arr[r]>arr[l]){
                temp.add(arr[r]);
                r++;
            }
            else{
                temp.add(arr[l]);
                l++;
                r++;
            }
        }
        while(l<=mid){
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
    static void mergeSort(int arr[],int low,int high){
        if(low==high) return;
        int mid=(low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer,String> map=new HashMap<>();
        for(int i=0;i<heights.length;i++){
            map.put(heights[i],names[i]);
        }
        mergeSort(heights,0,heights.length-1);
        String ans[]=new String[heights.length];
        int index=0;
        for(int i=0;i<heights.length;i++){
            ans[index++]=map.get(heights[i]);
        }
        return ans;

    }
}
