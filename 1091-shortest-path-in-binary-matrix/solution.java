class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if (grid[0][0] == 1 || grid[n-1][n-1] == 1)
            return -1;

        // there is a target, source
        // no diff cost associated or there is no weight on the edge
        // all have same cost -> reduce number of cells
        // in bfs its layer by layer first time you visit the target its the min

        Queue<int[]> q = new LinkedList<>();
        boolean visited[][] = new boolean[n][n];
        int path = 1;
        q.add(new int[]{0,0});

        int dir[][] = {
            {0,-1}, {0,1}, {-1,0}, {1,0},
            {-1,-1}, {-1,1}, {1,-1}, {1,1}
        };

        while(!q.isEmpty()){
            // 8 directions
            // if j = 0 -> no left
            // if i = 0 -> no top
            // if j = n-1 -> no right
            // if i = n-1 -> no bottom

            int size = q.size();
            for(int i=0;i<size;i++){
                int node[] = q.poll();
                int x = node[0];
                int y = node[1];

                // if(visited[x][y]) continue;

                // visited[x][y] = true;
                if(x==n-1 && y==n-1){ return path; }

                // go to each of the nodes in layer one by one
                /*
                int left = y==0? -1: grid[x][y-1];
                int right = y== n-1? -1: grid[x][y+1];
                int top = x==0? -1: grid[x-1][y];
                int bottom = x==n-1? -1: grid[x+1][y];
                int topLeft = x>0&&y>0? grid[x-1][y-1]:-1;
                int topRight = x>0&&y<n-1? grid[x-1][y+1]:-1;
                int bottomLeft = x<n-1&&y>0? grid[x+1][y-1]:-1;
                int bottomRight = x<n-1&&y<n-1? grid[x+1][y+1]:-1;

                if(left == 0){
                    q.add(new int[]{x,y-1});
                }

                if(right == 0){
                    q.add(new int[]{x,y+1});
                }

                if(top == 0){
                    q.add(new int[]{x-1,y});
                }

                if(bottom == 0){
                    q.add(new int[]{x+1,y});
                }

                if(topLeft == 0){
                    q.add(new int[]{x-1,y-1});
                }

                if(topRight == 0){
                    q.add(new int[]{x-1,y+1});
                }

                if(bottomLeft == 0){
                    q.add(new int[]{x+1,y-1});
                }

                if(bottomRight == 0){
                    q.add(new int[]{x+1,y+1});
                }
                */

                for(int d[]: dir){
                    int inx = x + d[0];
                    int iny = y + d[1];

                    if(inx>=0 && inx<n && iny>=0 && iny<n 
                    && !visited[inx][iny] && grid[inx][iny] == 0){
                        visited[inx][iny] = true;
                        q.add(new int[]{inx,iny});
                    }
                }
            }
            path++;
        }
        return -1;
    }
}
/*
private int distance(int x1, int y1, int x2, int y2){
        return Math.pow((x1-x2),2) + Math.pow((y1-y2),2);
    }
    class Pair{
        int x;
        int y;
        Pair(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        // use A* but go to places only where there is 0 (the cost) and do not visit again and again 
        // length of the path: cells visited
        // value should be a pair, cost should be the euclidian distance
        // adj matrix coordinates where the numb is 0
        if(grid[0][0] == 1) return -1;
        // two way graph?? undirected??
        int n = grid.length;
        HashMap<Pair,ArrayList<Pair>> adj = new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] != 0) continue;
                // if j = 0 -> no left
                // if i = 0 -> no top
                // if j = n-1 -> no right
                // if i = n-1 -> no bottom

                int left = j-1;
                int right = j+1;
                int top = i-1;
                int bottom = i+1;

                Pair key = new Pair(i,j);

                if(left>=0 && grid[i][left] == 0) {
                    adj.computeIfAbsent(key, k-> new ArrayList<>()).add(new Pair(i,left));
                }

                if(right<n && grid[i][right] == 0){
                    adj.computeIfAbsent(key, k-> new ArrayList<>()).add(new Pair(i,right));
                }

                if(top>=0 && grid[top][j] == 0){
                    adj.computeIfAbsent(key, k-> new ArrayList<>()).add(new Pair(top,j));
                }

                if(bottom<n && grid[bottom][j] == 0){
                    adj.computeIfAbsent(key, k-> new ArrayList<>()).add(new Pair(bottom,j));
                }
            }
        }

        PriorityQueue<int[]> openList = new PriorityQueue<>(a,b) -> a[2]-b[2]);
        Set<Pair> closedList = new HashSet<>();

        int gscore[] = new int[n*n];
        Arrays.fill(gscore,Integer.MAX_VALUE);

        gscore[0] = 0;
        openList.add(new int[]{0,0,0});

        while(!openList.isEmpty()){
            int[] cell = openList.poll();
            int x1 = cell[0];
            int y1 = cell[1];
            int h = cell[2];

            Pair pair = new Pair(x1,y1);
            if(closedList.contains(pair)) continue;
            closedList.add(pair);

            for(Pair pair: adj.getOrDefault(key, new ArrayList<>())){
                int x2 = pair.x;
                int y2 = pair.y;
                
                int tentativeG;
                if(gscore[2*x1+y1] == Integer.MAX_VALUE) tentativeG = Integer.MAX_VALUE;
                else tentativeG = gscore[2*x1+y1] + distance(x1,y1,x2,y2);

                if(tentativeG<gscore[2*x2+y2]){
                    openList.add(new int[]{x2,y2,gscore[2*x2+y2]+distance(x2,y2,n-1,n-1)});
                    gscore[2*x2+y2] = tentativeG;
                }
            }
        }

        return closedPath.size();
        }*/
