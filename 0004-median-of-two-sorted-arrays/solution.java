class Solution {
    private static double singleArray(int[]nums){
        int n= nums.length,mid=n/2;
        if(n%2==0){
            return (double)(nums[mid-1]+nums[mid])/2.0;
        }
        return (double)nums[mid];
    }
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

        // int n1=0,n2=0,count=0,n=nums1.length+nums2.length,prev=-1,cur=-1;
        // boolean even = (n%2==0)?true:false;
        // if(n==1) {
        //     if(nums1.length==0) return nums2[0];
        //     else return nums1[0];
        // }
        // while(n1<nums1.length&&n2<nums2.length){
        //     if(nums1[n1]<nums2[n2]){
        //         count++;
        //         cur = nums1[n1++];
        //     }
        //     else {
        //         count++;
        //         cur = nums2[n2++];
        //     }
        //      if(count==(n/2+1)){
        //             if(even){
        //                 int sum = prev + cur;
        //                 return (float) sum/2.0;
        //             }
        //             else return (float) cur;
        //      }
        //      prev = cur;
        // }
        // while(n1<nums1.length){
        //     count++;
        //     cur = nums1[n1++];
        //     if(count==(n/2+1)){
        //             if(even){
        //                 int sum = prev + cur;
        //                 return (float) sum/2.0;
        //             }
        //             else return (float) cur;
        //      }
        //     prev=cur;
        // }
        // while(n2<nums2.length){
        //     count++;
        //     cur = nums2[n2++];
        //     if(count==(n/2+1)){
        //             if(even){
        //                 int sum = prev + cur;
        //                 return (float) sum/2.0;
        //             }
        //             else return (float) cur;
        //      }
        //     prev=cur;

        // }
        if(nums1.length>nums2.length) return findMedianSortedArrays(nums2,nums1);
        if(nums1.length==0) return singleArray(nums2);
        if(nums2.length==0) return singleArray(nums1);
        // high is the length of smallest item
        int small = nums1.length,big = nums2.length,n=small+big;
        boolean even = (n%2==0)?true:false;

        int low=0,high=small;
        while(low<=high){
            int mid1= low + (high-low)/2;
            int mid2= (n/2)-mid1;
            // end is left i.e 0
            int l1 = (mid1==0)?Integer.MIN_VALUE:nums1[mid1-1];
            int l2 = (mid2==0)?Integer.MIN_VALUE:nums2[mid2-1];
            // end is right length
            int r1 = (mid1==nums1.length)?Integer.MAX_VALUE:nums1[mid1];
            int r2 = (mid2==nums2.length)?Integer.MAX_VALUE:nums2[mid2];

            if(l1<=r2 && l2<=r1){
                if(even){
                    int sum = Math.max(l1,l2)+Math.min(r1,r2);
                    return (double) sum/2.0;
                }
                else
                return (double) Math.min(r1,r2);
            }
            // lessen the number elements from the small array
            else if(l1>r2) high = mid1-1;
            else low = mid1+1;
        }
        return (double) -1;
    }
}
