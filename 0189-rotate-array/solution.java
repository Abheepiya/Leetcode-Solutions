class Solution {
    public void rotate(int[] nums, int k) {
        // for(int i=0;i<k;i++){
        //     int temp1=nums[0],j;
        //     for(j=0;j<nums.length-1;j++){
        //     int temp2=nums[j+1];
        //      nums[j+1]=temp1;
        //      temp1=temp2;
        //     }
        //     if(j==nums.length-1){
        //         nums[0]=temp1;
        //     }
        // }
        ArrayList <Integer> temp=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        temp.add(nums[i]);
        for(int i=0;i<nums.length;i++){
            nums[(i+k)%nums.length]=temp.get(i);
        }
    }
}
