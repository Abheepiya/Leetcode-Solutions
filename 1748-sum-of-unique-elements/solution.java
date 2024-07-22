class Solution {
    public int sumOfUnique(int[] nums) {
       int sum=0;
    //    HashMap<Integer,Integer> map=new HashMap<>();
    //    for(int i=0;i<nums.length;i++){
    //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);
    //    }
    //    for(int i=0;i<nums.length;i++){
    //     if(map.get(nums[i])==1) {
    //         sum+=nums[i];
    //     }
    //    }
       int arr[]=new int[101];
       for(int i=0;i<nums.length;i++){
        arr[nums[i]]++;
       }
       for(int i=0;i<arr.length;i++){
        if(arr[i]==1)
        sum+=i;
       }
       return sum;
    }
}
