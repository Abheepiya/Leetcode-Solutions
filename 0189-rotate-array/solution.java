class Solution {
    public static void helper(int []arr,int start,int end){
        while(start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public static void rotater(int []arr,int n,int k){
        helper(arr,0,n-k-1);//rotate till the kth element //rotate left sub division
        helper(arr,n-k,n-1);//rotate right sub division
        helper(arr,0,n-1);//rotate whole
    }
    public void rotate(int[] nums, int k) {
        // for(int i=0;i<k;i++){
        //     int temp1=nums[0],j;
        //     for(j=0;j<nums.length;j++){
        //     int temp2=nums[(j+1)%nums.length];
        //      nums[(j+1)%nums.length]=temp1;
        //      temp1=temp2;
        //     }
            
        // }

        // ArrayList <Integer> temp=new ArrayList<>();
        // for(int i=0;i<nums.length;i++)
        // temp.add(nums[i]);
        // for(int i=0;i<nums.length;i++){
        //     nums[(i+k)%nums.length]=temp.get(i);
        // }
        k=k%nums.length;
        rotater(nums,nums.length,k);
    }
}
