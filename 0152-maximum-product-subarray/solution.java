class Solution {
    public int maxProduct(int[] nums) {
      // int max=Integer.MIN_VALUE, mul=1;
        if(nums.length==1) return nums[0];
        // for(int i=0;i<nums.length;i++){
        //     mul=1;
        //     for(int j=i;j<nums.length;j++){
        //         mul*=nums[j];
        //         max=Math.max(max,mul);
        //     }
        // }
    //     int count=0;
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]<0) count++;
    //     }
    //     if(count==nums.length){
    //         for(int j=0;j<nums.length;j++){
    //                mul*=nums[j];
    //                 max=Math.max(max,mul);
    //         }
    //     }
    //     else{
    //         int i=0;
    //         if(nums[0]==0){
    //             max=0;
    //             i=1;
    //         }
    //         for(;i<nums.length;i++){
    //             if(mul*nums[i]<0)
    //             mul=1;
    //             else{
    //                 mul*=nums[i];
    //                 max=Math.max(max,mul);
    //             }
    //         }
    //     }
    // return max;
    int max = Integer.MIN_VALUE;
       /* long mul=1;//nessasary long

        if (nums.length == 1) return nums[0];

          for (int i = 0; i < nums.length; i++) {
            mul = 1;
            for (int j = i; j < nums.length; j++) {
                mul *= nums[j];
                if (mul > Integer.MAX_VALUE) {
                    max = Math.max(max, Integer.MAX_VALUE);
                    break;
                } else if (mul < Integer.MIN_VALUE) {
                    max = Math.max(max, Integer.MIN_VALUE);
                    break;
                } else {
                    max = Math.max(max, (int) mul);
                }
            }
        }
        return max;*/

       long prefix=1,suffix=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(prefix==0)
            prefix=1;
            if(suffix==0)
            suffix=1;
            if((prefix*nums[i])>Integer.MAX_VALUE||(suffix*nums[n-i-1])>Integer.MAX_VALUE){
            max=Math.max(Integer.MAX_VALUE,max);
            break;
            }
             if((prefix*nums[i])<Integer.MIN_VALUE||(suffix*nums[n-i-1])<Integer.MIN_VALUE){
                max=Math.max(max,Integer.MIN_VALUE);
                break;
             }
            prefix*=nums[i];
            suffix*=nums[n-i-1];
            max=Math.max((int)prefix,max);
            max=Math.max((int)suffix,max);
        }
        return max;
    }
}
