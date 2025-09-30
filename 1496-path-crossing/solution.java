class Solution {
    public boolean isPathCrossing(String path) {
        // if cancels to 0 then true
        if(path.length() == 1) return false;
        int x = 0, y = 0;
        HashSet<String> set = new HashSet<>();
        set.add("0,0");
        for(char c: path.toCharArray()){
            if(c == 'N'){
                y++;
            } else if (c == 'E'){
                x++;
            } else if (c == 'S'){
                y--;
            } else {
                x--;
            }
            String str = x  + "," + y;
            if(set.contains(str)) return true;
            set.add(str);

            // if(x == 0 && y == 0) return true;
        }
        return false;
    }
}
