class NumArray {

    // private int nums[];
    // prefix sum
    private int prefixSum[];
    public NumArray(int[] nums) {
        // this.nums = nums;
        prefixSum = new int[nums.length+1];
        for(int i=0; i<nums.length;i++){
            prefixSum[i+1] = prefixSum[i] + nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        // int sum = 0;
        // for(int i=left; i<=right; i++){
        //     sum += nums[i];
        // }
        // return sum;
        // since it starts from 0 which is just for starting point
        return prefixSum[right+1] - prefixSum[left];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
