class Solution {
    public int findCenter(int[][] edges) {
        // HashMap<Integer,Integer> m = new HashMap<>();

        // for(int i=0;i<edges.length;i++){
        //     m.put(edges[i][0], m.getOrDefault(edges[i][0],0)+1);
        //     m.put(edges[i][1], m.getOrDefault(edges[i][1],0)+1);
        // }

        // for(Map.Entry<Integer,Integer> entry: m.entrySet()){
        //     if(entry.getValue() == m.size()-1){
        //         return entry.getKey();
        //     }
        // }

        // return -1;

        // star graph all should be connected to center but, the first 2 tells it which one is it 

        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) return edges[0][0];

        return edges[0][1];
    }
}
