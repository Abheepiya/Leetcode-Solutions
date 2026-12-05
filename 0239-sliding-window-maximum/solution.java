class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> q= new ArrayDeque<>();
        int n = nums.length;
        int ans [] = new int[n-k+1];
        int index = 0;

        // populate k
        for (int i=0;i<k;i++){
            while(!q.isEmpty() && nums[q.peekLast()]<=nums[i])
                q.pollLast();
            q.offerLast(i);
        }

        ans[index++] = nums[q.peekFirst()];

        for(int i=k;i<n;i++){
            // maintain window in dequeue
            // decreasing
            // offer poll peek
            // add remove get
            // q.peekFirst()+i <= k-1

            // before adding check if outofwindow: remove out of window
            if(!q.isEmpty() && q.peekFirst() == i-k){
                q.pollFirst();
            }

            // before adding if this is max we need not have previous less items from left of array(traversed ones)
            while(!q.isEmpty() && nums[q.peekLast()]<=nums[i])
                q.pollLast();
            
            q.offerLast(i);

            // Every step from i = k onward represents a complete window, so always record
            ans[index++] = nums[q.peekFirst()];
        }

        return ans;

        // PriorityQueue<Integer> p = new PriorityQueue<>((a,b) -> b-a);
        // right most max
        /*
        PriorityQueue<Integer> p = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        int l = 0;
        int r = 0;
        ArrayList<Integer> ar = new ArrayList<>();
        while(r<nums.length){
            p.add(nums[r]);
            if(r-l == k-1){
                ar.add(p.peek());
                p.remove(nums[l]);
                l++;
            }
            r++;
        }

        int ans[] = new int[ar.size()];
        for(int i=0;i<ans.length;i++){
            ans[i] = ar.get(i);
        }

        return ans;
        */
    }
}

    //  while(!q.isEmpty() && nums[q.peekLast()]<=nums[i]){
    //             if(i - q.peekFirst() == k-1)
    //                 ans[index++] = q.peekFirst();
    //             q.pollLast();
    //         }

    //         q.offerLast(i);

    //          if(i - q.peekFirst() == k-1)
    //                 ans[index++] = q.peekFirst();
