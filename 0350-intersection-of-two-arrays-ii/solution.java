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
        int[] resultArray=new int[result.size()];
        for(int i=0;i<result.size();i++){
            resultArray[i]=result.get(i);
        }
        return resultArray;
        
    }
}
