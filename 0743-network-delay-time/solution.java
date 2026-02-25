class Solution {

    // private void dfs(HashMap<Integer,HashMap<Integer,Integer>> adj, int s, boolean[] visited, int sum){
    //     for(MapEntry<Integer,Integer> child:map.getOrDefault(s,new HashMap<>).entrySet()){
    //         int v = child.getKey();
    //         int w = child.getValue();

    //         if(!visited[v]){
    //             return dfs()
    //         }
    //     }
    // }
    public int networkDelayTime(int[][] times, int n, int k) {
        // visit all nodes with min cost min spanning tree
        // not order, all should be visited
        HashMap<Integer,HashMap<Integer,Integer>> adj = new HashMap<>();
        for(int i=0;i<times.length;i++){
            int s = times[i][0];
            int d = times[i][1];
            int w = times[i][2];

            adj.computeIfAbsent(s,x->new HashMap<>()).put(d,w);
        }

        // dfs(adj,k, visited,sum);

        int [] cost = new int[n+1];
        Arrays.fill(cost,Integer.MAX_VALUE);

        int sum = 0;

        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->a[1]-b[1]);
        q.add(new int[]{k,0});
        cost[k] = 0;

        while(!q.isEmpty()){
            int[] node = q.poll();
            int value = node[0];
            int dis = node[1];

            if(dis>cost[value]) continue;

            for(Map.Entry<Integer,Integer> child: adj.getOrDefault(value, new HashMap<>()).entrySet()){
                int c = child.getKey();
                int w = child.getValue();

                // near to start
                if(cost[c]>dis+w){
                    cost[c] = dis+w;
                    q.add(new int[]{c,dis+w});
                }
            }
            
        }

        for(int i=1;i<=n;i++){
            if(cost[i] == Integer.MAX_VALUE) return -1;
            sum = Math.max(sum,cost[i]);
        }
        return sum;
    }
}
