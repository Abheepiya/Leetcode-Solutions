class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        HashSet<Integer> unique=new HashSet<>();
        int thirdMax=0;
        for(int i=0;i<nums.length;i++){
            if(unique.add(nums[i]))
             q.offer(nums[i]);
        }
        //if there are less than 3 uniques return the max
        if(unique.size()<3) 
        return q.poll();
        //else if atleat 3 unique
       for(int i=0;i<3;i++){
        thirdMax=q.poll();
       }
        return thirdMax;
    }
}
