class Solution {
    /*
    private boolean dfs_draft(HashMap<Integer,ArrayList<Integer>> adj, int u, boolean isVisited[], boolean inPath[]){
        if(adj.get(u).size() == 0) return true;
        isVisited[u] = true;
        inPath[u] = true;
        for(int c:adj.get(u)){
            if(!isVisited[c]){
                if(dfs_draft(adj,c,isVisited,inPath)) return true;
            } else if (inPath[u]){
                return true;
            }
        }
        inPath[u] = false;
        return false;
    }
    */
    private void dfs(int[][] isConnected, int u, boolean[] isVisited){
        isVisited[u] = true;
        for(int i=0;i<isConnected.length;i++){
            // isConnected[u][i] child
            if(isConnected[u][i] == 1 && !isVisited[i]){
                dfs(isConnected,i,isVisited);
            }
        }
    }
    private void bfs(int[][] isConnected, int u, boolean[] isVisited){
        Queue<Integer> q = new LinkedList<>();
        q.add(u);

        while(!q.isEmpty()){
            int n = q.poll();
            isVisited[n] = true;

            for(int i=0;i<isConnected.length;i++){
                if(isConnected[n][i] == 1 && !isVisited[i]){
                    q.add(i);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
       // find the components
       // how many indegree 0
       /*
        HashMap<Integer,ArrayList<Integer>> adj = new HashMap<>();
        for(int i=0;i<isConnected.length;i++){
            adj.put(i,new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected.length;j++){
                if(i!=j && isConnected[i][j]==1){
                    adj.get(i).add(j);
                }
            }
        }
        */
        int count = 0;
        boolean isVisited[] = new boolean[isConnected.length];
        // boolean inPath[] = new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++){
            if(!isVisited[i]){
                // if(dfs(adj,i,isVisited,inPath)) count++;
                // dfs(isConnected,i,isVisited);
                bfs(isConnected,i,isVisited);
                count++;
            }
        }
        return count;
    }
}
