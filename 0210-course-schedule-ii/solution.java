class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //0,1: 1->0
        // first go to the left side if its  right side is not visited then visit from right

        //put a bfs, as u visit put it inside the array

        // adj -> do it

        // if no prerequsites vist all
        if(prerequisites.length == 0) {
            int res[] = new int[numCourses];
            Arrays.setAll(res, i->i);
            return res;
        }

        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
        int[] indegree = new int[numCourses];

        for(int[] p:prerequisites){
            adj.computeIfAbsent(p[1], k-> new ArrayList<>()).add(p[0]);
            indegree[p[0]]++;
        }

        // ArrayList<Integer> visited = new ArrayList<>();
        int visited[] = new int[numCourses];
        int index = 0;

        // go in indgree order
        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0) q.add(i);
        }

        while(!q.isEmpty()){
            // to be visited
            int n = q.poll();

            // if(visited.contains(n)) continue;

            // in degree -> topological sort??

            // visited.add(n);
            visited[index++] = n;

            for(int c:adj.getOrDefault(n,new ArrayList<>())){
                // if child's indgree is zero visit if not negate the indgree
                indegree[c]--;
                if(indegree[c] == 0){
                    q.add(c);
                }
            }
        }

        // if(visited.size() != numCourses) return new int[]{};

        // return visited.stream().mapToInt(Integer::intValue).toArray();

        return index==numCourses?visited:new int[0];
    }
}
