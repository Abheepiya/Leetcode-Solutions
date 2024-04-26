// class Solution {
//     public int removeDuplicates(int[] nums) {
//        // ArrayList<Integer> array=new ArrayList<>();
//         int unique=0,index,endpointer=nums.length-1,flag;
//         for(int i=0;i<nums.length;i++){
//             index=i+1;
//             flag = 0;
//            while(index < nums.length && nums[i] == nums[index]){
//             index++;
//             flag=1;
//            }
//            if(flag==1&&i+1<nums.length&&index<nums.length){
//            nums[i+1]=nums[index];
//            unique++;
//            }
//         }
//         return unique+1;
//     }
// }
class Solution {
    public int removeDuplicates(int[] nums) {
        int unique = 1; 
        int index = 1; 
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[index] = nums[i];
                unique++; 
                index++; 
            }
        }
        return unique;
    }
}
