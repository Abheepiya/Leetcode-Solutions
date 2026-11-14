class RecentCounter {
    ArrayList<Integer> counter;
    public RecentCounter() {
      counter = new ArrayList<>();  
    }
    
    private int bs(int n, int l, int h){
        while (l<=h){
            int m = l + (h - l) / 2;
            if (counter.get(m) == n) return m;
            else if(counter.get(m)>n){
                h = m - 1;
            } else {
                l = m + 1;
            }
        }
            return l;
    }

    public int ping(int t) {
        counter.add(t);
        int n = t - 3000;
        int s2 = counter.size();
        if (n<0) return s2;
        // is n between something i need to check but how, number greater than
        int s1 = bs(n, 0, s2-1);

        return s2-s1;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
