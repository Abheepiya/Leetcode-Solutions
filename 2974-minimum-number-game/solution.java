class Solution {
    public int[] numberGame(int[] nums) {
        Arrays.sort(nums);
        int length=nums.length;
        int count=0;
        int arr[]=new int[length];
        // Stack<Integer> removedElement=new Stack<>();
        // for(int i=0;i<length;i+=2){
        //     removedElement.push(nums[i]);
        //     removedElement.push(nums[i+1]);
        //     arr[count++]=removedElement.peek();
        //     removedElement.pop();
        //     arr[count++]=removedElement.peek();
        //     removedElement.pop();
            
        // }
         for (int i = 0; i < nums.length; i += 2) {
            arr[count++] = nums[i+1];
            arr[count++] = nums[i];
           
        }
        return arr;
    }
}
