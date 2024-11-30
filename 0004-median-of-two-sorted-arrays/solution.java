class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // if odd then odd index take it from arr/2

        // if even then find the index and make -1 + this ka element/2

         int res[] = new int[nums1.length+nums2.length];
        int index=0;
        // merge
        int a1 = 0,a2=0;
        while(a1<nums1.length&&a2<nums2.length){
            if(nums1[a1]<=nums2[a2]){
                res[index++]=nums1[a1++];
            }
            else{
                res[index++]=nums2[a2++];
            }
        }
        while(a1<nums1.length) res[index++]=nums1[a1++];
        while(a2<nums2.length) res[index++]=nums2[a2++];
        if(res.length == 1) return (float)res[0];
       if(res.length%2!=0){
        int i = res.length/2;
        return (float) res[i];
       }
       else if(res.length%2==0){
        int i = res.length/2;
        int sum = res[i-1]+res[i];
        return (float) sum/2;
       }
       return -1;
    }
}
