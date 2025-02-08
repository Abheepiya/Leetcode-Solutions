class Solution {
    private static boolean isContent(int greed, ArrayList<Integer> sizes){
        int low=0,high=sizes.size()-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            // will be content
            if(sizes.get(mid)>=greed)
                high = mid-1;// try to make the size less for others
            else
                low = mid+1;    
        }
        if(low<sizes.size() && sizes.get(low)>=greed) {
            sizes.remove(low);
            return true;
        }
        return false;
    }
    public int findContentChildren(int[] g, int[] s) {
         if(s.length<0) return 0;
         int contentChild = 0;
        // min for each assign
        /*
        ArrayList<Integer> sizes = new ArrayList<>();
        for(int size:s){
            sizes.add(size);
        }
        Collections.sort(sizes);
        
        for(int i=0;i<g.length;i++){
            if(isContent(g[i],sizes)){
                contentChild++;
            }
        }
        */
        Arrays.sort(g);
        Arrays.sort(s);
        int i =0;
        // if the person with min content only cannot get cookie with size s 
        // after it will also be not contented with it
        for(int j = 0; j<s.length; j++){
            if(i<g.length && s[j]>= g[i]){
                contentChild++;
                i++;
            }
            if(i==g.length) break;
        }
        return contentChild;
    }
}
