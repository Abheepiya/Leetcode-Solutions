class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // Start from i traverse come back to i
        // n^2 but needed nlogn
        int res[] = new int[nums.length];
        /*
        Arrays.fill(res,-1);
        for(int i=0;i<nums.length;i++){
            int j = (i+1)%nums.length;
            for(;j!=i;j=(j+1)%nums.length){
                if(nums[i]<nums[j]){
                    res[i] = nums[j];
                    break;
                }
            }
        }
        */

        // from last loop and put to stack
        Stack<Integer> st = new Stack<>();
        /*
        for(int i=nums.length-1;i>=0;i--){
            // while the element on top is less pop
            while(!st.isEmpty() && st.peek()<=nums[i]){
                st.pop();
            }
            res[i] = st.isEmpty()?-1:st.peek();
            st.push(nums[i]);
        }
        */
        int n =nums.length;
        for(int i=2*(n-1);i>=0;i--){
            int cur = nums[i%n];
            while(!st.isEmpty() && nums[st.peek()]<=cur){
                st.pop();
            }
            res[i%n] = st.isEmpty()?-1:nums[st.peek()];
            st.push(i%n);
        }
        return res;
    }
}
