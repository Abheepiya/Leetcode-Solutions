class Solution {
    public int sumSubarrayMins(int[] arr) {
        // find sub array in each subarray what is the min
        long sum=0;
        // For each element check till where it is min, from both side 1st min from left and right

        // left min
        int left[] = new int[arr.length];
        int right[] = new int[arr.length];

        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            left[i]=st.isEmpty()?i+1:i-st.peek();
            st.push(i);
        }
        st.clear();

        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            right[i]=st.isEmpty()?arr.length-i:st.peek()-i;
            st.push(i);
        }
        // sum of min of each sub array
        long mod = 1_000_000_007;
        for(int i=0;i<arr.length;i++){
            long count = ((long) left[i] * right[i] * arr[i])%mod;
            sum = (sum + count) % mod;
        }
        return (int) sum;
    }
}

  /*
        long mod = (int) (1e9+7);
        for(int i=0;i<arr.length;i++) sum+=arr[i];
        for(int i=0;i<arr.length-1;i++){
            int min = arr[i];
            for(int j=i+1;j<arr.length;j++){
                min = Math.min(arr[j],min);
                sum+=min%mod;
            }
        }
        */
