class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       // find common elements
       // smaller element must be put in set
       Set<Integer> s= new HashSet<>();
       ArrayList<Integer> ar = new ArrayList<>();
       if(nums1.length< nums2.length){
            for(int num:nums1){
                s.add(num);
            }
            for(int num:nums2){
                if(s.contains(num)){
                    ar.add(num);
                    s.remove(num);
                }
            }
       } else {
            for(int num:nums2){
                s.add(num);
            }
            for(int num:nums1){
                if(s.contains(num)){
                    ar.add(num);
                    s.remove(num);
                }
            }
       }
       int res[] = new int[ar.size()];
       for(int i=0;i<ar.size();i++){
            res[i] = ar.get(i);
       }
       return res;
    }
}
