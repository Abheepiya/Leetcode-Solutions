class Solution {
    private static long sumLargest(int [] nums){
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        int left[] = new int[nums.length];
        int right[] = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();
            left[i] = st.isEmpty()?i+1:i-st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i]) st.pop();
            right[i] = st.isEmpty()?nums.length-i:st.peek()-i;
            st.push(i);
        }

        // long mod = 1_000_000_007;
        for(int i=0;i<nums.length;i++){
            long count =(long) left[i] * right[i] * nums[i];
            sum = (long) sum+count;
        }
        return sum;
    }
    private static long sumSmallest(int nums[]){
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        int left[] = new int[nums.length];
        int right[] = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
            left[i] = st.isEmpty()?i+1:i-st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            right[i] = st.isEmpty()?nums.length-i:st.peek()-i;
            st.push(i);
        }

        // long mod = 1_000_000_007;
        for(int i=0;i<nums.length;i++){
            long count =(long) left[i] * right[i] * nums[i];
            sum = (long) sum+count;
        }
        return sum;
    }
    public long subArrayRanges(int[] nums) {
       
        // long mod = 1_000_000_007;
        long largest = sumLargest(nums);
        long smallest= sumSmallest(nums);
        System.out.print(smallest+" "+largest);
        // return (largest - smallest + mod) % mod;
        return largest-smallest;
    }
}

 // diff between largest and smallest in each sub array
        // sum these diffs
        // 1 <= nums.length <= 1000 : O(n^2) possible
        // -109 <= nums[i] <= 109
        /*
        long sum=0;
        for(int i=0;i<nums.length-1;i++){
            int min = nums[i];
            int max = nums[i];
            for(int j=i+1;j<nums.length;j++){
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);
                sum += max-min;
            }
        }
        return sum;
        */
