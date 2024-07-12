class Solution {
    public int subarraySum(int[] nums, int k) {
        // int left=0,right=0,sum=0,count=0;
        // if(nums.length==1){
        //     return (nums[0]==k)?1:0;
        // }
        // while(right<nums.length&&left<=right){
        //     sum+=nums[right];
        //     //if the sum exceeds the target
        //     while(left<=right&&sum>k){
        //         sum-=nums[left];
        //         left++;
        //     }
        //     if(sum==k){
        //         count++;
        //     }
        //     right++;
        // }
        // return count;

//         HashMap<Integer,Integer> prefixMap=new HashMap<>();
//         //prefix sum look up table
//         int sum=0;
//         int count=0;
// for(int i=0;i<nums.length;i++){
//     sum+=nums[i];
//     if(prefixMap.containsKey(sum-k)){
//         count++;
//     }
//     else if(sum==k||nums[i]==k)
//     count++;
//     if(!prefixMap.containsKey(sum))
//             prefixMap.put(sum,i);
// }
//       return count; 
int n=nums.length,count=0;
    // for(int i=0;i<n;i++){
    //     int sum=0;
    //     for(int j=i;j<n;j++){
    //         sum+=nums[j];
    //         if(sum==k) count++;
    //     }
    // }
    HashMap <Integer,Integer> prefixSumCount=new HashMap<>();
    prefixSumCount.put(0,1);
    int sum=0;
    for(int i=0;i<nums.length;i++){
        sum+=nums[i];
        if(prefixSumCount.containsKey(sum-k)){
            count+=prefixSumCount.get(sum-k);
        }
     
            prefixSumCount.put(sum,prefixSumCount.getOrDefault(sum,0)+1);
        
    }
     return count;
     }
}
