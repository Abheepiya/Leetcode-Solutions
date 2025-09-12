class Solution {
    public String convert(String s, int numRows) {
        // for first and last row its (numRows-1)*2 
        // for all other rows the jump decreases as the row number increases so it is (numRows-1)*2-2*i

        if(numRows == 1) return s;
        
        StringBuilder str = new StringBuilder();
        int cycleLen = 2 * (numRows - 1);

        for (int i = 0; i < numRows; i++) {
            int j = i;
            boolean down = true; // to alternate jumps
            while (j < s.length()) {
                str.append(s.charAt(j));

                if (i == 0 || i == numRows - 1) {
                    // top or bottom row → single jump
                    j += cycleLen;
                } else {
                    // alternate between downward & upward diagonal jumps
                    if (down) {
                        j += cycleLen - 2 * i; 
                    } else {
                        j += 2 * i;
                    }
                    down = !down;
                }
            }
        }
        return str.toString();
    }
}
