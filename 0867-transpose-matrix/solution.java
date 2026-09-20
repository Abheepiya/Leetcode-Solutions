class Solution {
    public int[][] transpose(int[][] matrix) {
        // row to column colum to row
        int r = matrix.length;
        int c = matrix[0].length;
        int ans[][] = new int[c][r];
        // col but row of ans
        for(int i=0;i<c;i++){
            // row, but col of ans
            for(int j=0;j<r;j++){
                ans[i][j] = matrix[j][i];
            }
        }

        return ans;
    }
}
