class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1=0,p2=0;
        int resultIndex=0;
        int r=m;
        if(nums1[0]==0&&m==1){
            nums1[0]=nums2[0];
        }
        while(r<m+n&&p2<n){
            nums1[r++]=nums2[p2++];
        }
        Arrays.sort(nums1);
    }
}
