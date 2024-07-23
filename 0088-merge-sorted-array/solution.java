class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1=m-1,p2=n-1;
        int resultIndex=m+n-1;
       // int r=m;
        if(nums1[0]==0&&m==1){
            nums1[0]=nums2[0];
        }
        // while(r<m+n&&p2<n){
        //     nums1[r++]=nums2[p2++];
        // }
        // Arrays.sort(nums1);

        //sort from last : do not override existing values
        while(p1>=0&&p2>=0&&resultIndex>=0){
            if(nums1[p1]>nums2[p2]){
                nums1[resultIndex--]=nums1[p1--];
            }
            else{
                  nums1[resultIndex--]=nums2[p2--];
            }
        }
        while(p1>=0&&resultIndex>=0){
            nums1[resultIndex--]=nums1[p1--];
        }
         while(p2>=0&&resultIndex>=0){
            nums1[resultIndex--]=nums2[p2--];
        }
    }
}
