class Solution {
    public int minBitFlips(int start, int goal) {
        // xor
        // right shift
        int res = start ^ goal;
        int flips = 0;
        while(res>0){
            if((res&1)==1) flips++;
            res = res>>1;
        }
        return flips;
    }
}
