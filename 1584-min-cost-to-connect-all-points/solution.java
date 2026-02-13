class Solution {
    class Triplet {
        int parent, value, cost;
        Triplet(int p,int v, int c){
            parent = p;
            value = v;
            cost = c;
        }
    }
    public int minCostConnectPoints(int[][] points) {
        // first find the adj matrix by cost to connect every other point
        // 0th point 1st point...
        HashMap<Integer,ArrayList<int[]>> adj = new HashMap<>();

        for(int i=0;i<points.length;i++){
            for(int j=i;j<points.length;j++){
                int x1 = points[i][0];
                int y1 = points[i][1];

                int x2 = points[j][0];
                int y2 = points[j][1];

                int cost = Math.abs(x1-x2)+Math.abs(y1-y2);

                adj.putIfAbsent(i, new ArrayList<>());
                adj.putIfAbsent(j, new ArrayList<>());

                adj.get(i).add(new int[]{j,cost});
                adj.get(j).add(new int[]{i,cost});
            }
        }

        PriorityQueue<Triplet> q = new PriorityQueue<>((a,b) -> a.cost-b.cost);
        boolean visited[] = new boolean[points.length];
        int sum = 0;

        q.add(new Triplet(-1,0,0));

        while(!q.isEmpty()){
            Triplet node = q.poll();
            int p = node.parent;
            int v = node.value;
            int c = node.cost;
        
            if(visited[v]) continue;

            visited[v] = true;
            sum+=c;

            for(int[] e:adj.get(v)){
                int child = e[0];
                int cost = e[1];

                if(child!=p && !visited[child]){
                    q.add(new Triplet(v,child,cost));
                } 
            }
        }
        return sum;
    }
}
