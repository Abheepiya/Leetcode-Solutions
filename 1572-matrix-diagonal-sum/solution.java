class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        // int r = mat.length;
        // int c = mat[0].length;
        // for (int i=0;i<r;i++){
        //     for (int j=0;j<c;j++){
        //         if(i==j || j==c-i-1) 
        //             sum+=mat[i][j];
        //     }
        // }
        int n = mat.length;
        for(int i=0;i<n;i++){
            sum+= mat[i][i];
            sum+= mat[i][n-i-1];
        }

        // to remove duplicates of odd n*n
        if(n%2==1){
            sum-= mat[n/2][n/2];
        }
        return sum;
    }
}
