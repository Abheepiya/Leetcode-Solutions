class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> tempArray=new ArrayList<>();
         ArrayList<Integer> result=new ArrayList<>();
        for(int i=0;i<nums2.length;i++)
        tempArray.add(nums2[i]);
        for(int i=0;i<nums1.length;i++){
            if(tempArray.contains(nums1[i])){
                result.add(nums1[i]);
               tempArray.remove(Integer.valueOf(nums1[i]));
            }
        }
        
        // Arrays.sort(nums1);
        // Arrays.sort(nums2);
        // int p1=0,p2=0;
        // while(p1<nums1.length&&p2<nums2.length){
        //     if(nums1[p1]==nums2[p2]){
        //         result.add(nums1[p1]);
        //         p1++;
        //         p2++;
        //     }
        //     else if(nums1[p1]<nums2[p2]) p1++;
        //     else p2++;
        // }
         int[] resultArray=new int[result.size()];
        for(int i=0;i<result.size();i++){
            resultArray[i]=result.get(i);
        }
        return resultArray;
        
    }
}
