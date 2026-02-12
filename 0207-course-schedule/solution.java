class Solution {

    private boolean dfs(HashMap<Integer,ArrayList<Integer>> adj,int u,boolean[] visited,boolean[] inPath){
        visited[u] = true;
        inPath[u] = true;

        for(int c:adj.get(u)){
            if(!visited[c]){
                if(dfs(adj,c,visited,inPath)) return true;
            } else if(inPath[c]){
                return true;
            }
        }

        inPath[u] = false;
        return false;
    }

    private boolean bfs(HashMap<Integer,ArrayList<Integer>> adj, int indegree[], int numCourses){
        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0) q.add(i);
        }
        int count = 0;
        while(!q.isEmpty()){
            int u = q.poll();
            count++;

            for(int c:adj.get(u)){
                indegree[c]--;
                if(indegree[c] == 0) q.add(c);
            }
        }

        // not all nodes visited stuck then there is a cycle
        if(count!=numCourses){
            return false; // cannot complete courses
        }
        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 0,1 = 0 -> 1
        // if you can visit all nodes and no cycle no dead lock, indegree and outdegree 0 return false

        // adj matrix
        HashMap<Integer,ArrayList<Integer>> adj = new HashMap<>();
        for(int i=0;i<numCourses;i++){
            adj.put(i,new ArrayList<Integer>());
        }

        int indegree[] = new int[numCourses];
        // int outdegree[] = new int[numCourses];

        for(int[] e:prerequisites){
            adj.get(e[0]).add(e[1]);
            // outdegree[e[0]]++;
            indegree[e[1]]++;
        }

        // condition early return 

        /*
        // 1. when the indegree and out degree is 0 
        // if no prerequisites then can complete: testcases work like that
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0 && outdegree[i] == 0) return false;
        }

        */

        // 2. detect cycle, is present false = deadlock, directed graph

        // dfs
        /*
        boolean[] visited = new boolean[numCourses];
        boolean[] inPath = new boolean[numCourses];
        for(int u:adj.keySet()){
            if(!visited[u]){
                if(dfs(adj,u,visited,inPath)) return false;
            }
        }

        return true;
        */

        // bfs
        return bfs(adj,indegree,numCourses);
    }
}
