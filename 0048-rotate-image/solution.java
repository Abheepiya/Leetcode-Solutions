class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        // int temp[][]=new int[n][n];
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<n;j++){
        //         temp[j][n-i-1]=matrix[i][j];
        //     }
        // }
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<n;j++){
        //         matrix[i][j]=temp[i][j];
        //     }
        // }
        //transpose only one half of diagonal upper part 
        //so the column length should decrease as the row size increase so start from j=i
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(i!=j){//not a priniciple diagonal
                    int temp=matrix[i][j];
                    matrix[i][j]=matrix[j][i];
                    matrix[j][i]=temp;
                }
            }
        }
        //reverse the row
        for(int i=0;i<n;i++){
            int left=0,right=n-1;
            while(left<right){
                    int temp=matrix[i][left];
                    matrix[i][left]=matrix[i][right];
                    matrix[i][right]=temp;
                    left++;
                    right--;
            }
        }
    }
}
