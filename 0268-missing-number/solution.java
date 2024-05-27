//My approach
// O(nlogn) and 0(1)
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
//O(n^2) and O(1)
// class Solution {
//     public int missingNumber(int[] nums) {
//         int flag=0;
//         int check;
//         for(check=1;check<=nums.length;check++){
//             flag=0;
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]==check){
//             flag=1;
//             break;
//             }
//         }
//         if(flag==0) return check;
//         }
//         return 0;
//     }
// }

//better 
//O(n) and O(n)
// class Solution {
//     public int missingNumber(int[] nums) {
//        int a[]=new int[nums.length+1];
//        for(int i=1;i<=nums.length;i++){
//         a[i]=0;
//        }
//        for(int i=0;i<nums.length;i++){
//         a[nums[i]]++;
//        }
//        for(int i=1;i<=nums.length;i++){
//         if(a[i]==0)
//         return i;
//        }
//        return 0;
//     }
// }

//optimal 1
// O(n) and O(1)
// class Solution {
//     public int missingNumber(int[] nums) {
//         //n ntural number formula obiously sinsce starts from 1 to n
//         int sum=(nums.length*(nums.length+1))/2;
//         int input=0;
//         for(int i=0;i<nums.length;i++){
//             input+=nums[i];
//         }
//         return sum-input;
//     }
// }

//optimal 2
class Solution {
    public int missingNumber(int[] nums) {
       // 2 same element xor is 0
      int xor1=0,xor2=0;
      for(int i=0;i<nums.length;i++){
        xor2=xor2^nums[i];
        xor1=xor1^(i+1);
      }
      return (xor1 ^ xor2); // the missing number
}
}
