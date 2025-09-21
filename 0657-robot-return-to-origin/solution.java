class Solution {
    public boolean judgeCircle(String moves) {
        // D cancels U
        // L cancels R
        // if start only D or L not possible
        // should come to zero
        if(moves.length() == 1) return false;

        int x = 0, y = 0;
        for(char c: moves.toCharArray()){
            if(c == 'U'){
                y++;
            } else if(c == 'R'){
                x++;
            } else if(c == 'D'){
                y--;
            } else{
                x--;
            }
        }
        return (x == 0 && y == 0);
    }
}
