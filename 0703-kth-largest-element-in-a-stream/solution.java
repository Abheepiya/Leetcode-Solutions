class KthLargest {
    int k;
    ArrayList<Integer> numsList=new ArrayList<>();
    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int num:nums)
        numsList.add(num);
    }
    
    public int add(int val) {
        numsList.add(val);
        numsList.sort(null);
        return numsList.get(numsList.size()-k);
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */
