class Solution {
    public void nextPermutation(int[] nums) {
        /*
        Note : Array will be sorted except that point
        1. Longest prefix match : such that the array leads to next maximum value (Come from right)
        2. Find the sudden drop : find element at index i suxh that arr[i]<arr[i+1] (Come from right)
        3. Swap : swap the selected element with the immediate next large element (Come from right)
        4. Fill : fill the left over in sorted order or just from +1 index till last
        */

        //2
        // observation : last element of array need not be considered for swapping since there is no combnation possible from only one element
       int n = nums.length;
        
        // Step 1: Find the largest index `i` such that nums[i] < nums[i + 1]
        int index = -1;
        for (int i = n - 2; i >= 0; i--) {
            //find sudden drop
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }
        
        // Step 2: If no such index exists, the array is in descending order
         //edge case the last permutation so put it back to first permutation
        // reverse the whole array:
        if (index == -1) {
            for(int i=0;i<n;i++){
                if(i<n-i-1){
                    int temp=nums[i];
                    nums[i]=nums[n-i-1];
                    nums[n-i-1]=temp;
                }
            }
            return;
        }
        
        // Step 3: Find the largest index `j` greater than `index` such that nums[i] > nums[index]
        int next = -1;
        for (int i = n - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                next = i;
                break;
            }
        }
        
        // Swap the values at `index` and `next`
        if(next!=-1){
             int temp = nums[index];
        nums[index] = nums[next];
        nums[next] = temp;
        }
        
        // Step 4: Reverse the subarray from index + 1 to the end
        //fill left over by reversing
        reverse(nums, index + 1, n - 1);
    }
    
    // Helper method to reverse a subarray from start to end indices
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
}
}
