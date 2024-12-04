class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // if odd then odd index take it from arr/2

        // if even then find the index and make -1 + this ka element/2

    //      int res[] = new int[nums1.length+nums2.length];
    //     int index=0;
    //     // merge
    //     int a1 = 0,a2=0;
    //     while(a1<nums1.length&&a2<nums2.length){
    //         if(nums1[a1]<=nums2[a2]){
    //             res[index++]=nums1[a1++];
    //         }
    //         else{
    //             res[index++]=nums2[a2++];
    //         }
    //     }
    //     while(a1<nums1.length) res[index++]=nums1[a1++];
    //     while(a2<nums2.length) res[index++]=nums2[a2++];
    //     if(res.length == 1) return (float)res[0];
    //    if(res.length%2!=0){
    //     int i = res.length/2;
    //     return (float) res[i];
    //    }
    //    else if(res.length%2==0){
    //     int i = res.length/2;
    //     int sum = res[i-1]+res[i];
    //     return (float) sum/2;
    //    }
    //    return -1;

        int n1=0,n2=0,count=0,n=nums1.length+nums2.length,prev=-1,cur=-1;
        boolean even = (n%2==0)?true:false;
        if(n==1) {
            if(nums1.length==0) return nums2[0];
            else return nums1[0];
        }
        while(n1<nums1.length&&n2<nums2.length){
            if(nums1[n1]<nums2[n2]){
                count++;
                cur = nums1[n1++];
            }
            else {
                count++;
                cur = nums2[n2++];
            }
             if(count==(n/2+1)){
                    if(even){
                        int sum = prev + cur;
                        return (float) sum/2.0;
                    }
                    else return (float) cur;
             }
             prev = cur;
        }
        while(n1<nums1.length){
            count++;
            cur = nums1[n1++];
            if(count==(n/2+1)){
                    if(even){
                        int sum = prev + cur;
                        return (float) sum/2.0;
                    }
                    else return (float) cur;
             }
            prev=cur;
        }
        while(n2<nums2.length){
            count++;
            cur = nums2[n2++];
            if(count==(n/2+1)){
                    if(even){
                        int sum = prev + cur;
                        return (float) sum/2.0;
                    }
                    else return (float) cur;
             }
            prev=cur;

        }
        return (float) -1;
    }
}
