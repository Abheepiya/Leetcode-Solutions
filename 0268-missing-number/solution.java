// class Solution {
//     public int missingNumber(int[] nums) {
//         int check=0;
//         Arrays.sort(nums);
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]!=check)
//             return check;
//             check++;
//         }
//         return check;
//     }
// }

//brute force
class Solution {
    public int missingNumber(int[] nums) {
        int flag=0;
        int check;
        for(check=1;check<=nums.length;check++){
            flag=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==check){
            flag=1;
            break;
            }
        }
        if(flag==0) return check;
        }
        return 0;
    }
}
