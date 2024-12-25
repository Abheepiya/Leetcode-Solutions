class Solution {
    public int[] findPeakGrid(int[][] mat) {
        // left = -1 right = -1 top = -1 bottom = -1

        // row
        // if presentRow - 1 is possible then update the top 
        // if presentRow + 1 is possible then update the bottom

        // col 
        // if presentCol - 1 is possible then update the left 
        // if presentCol + 1 is possible then update the right
       
       // if present is greater than all those return the presentRow and presentCol
        int result[] = new int[2];
        result[0]=-1;
        result[1]=-1;
    //    for(int presentRow = 0; presentRow<mat.length; presentRow++){
    //     for(int presentCol = 0; presentCol<mat[0].length; presentCol++){
    //         int top=-1,bottom=-1,left=-1,right=-1;
    //         if(presentRow!=0) top = mat[presentRow-1][presentCol];
    //         if(presentRow!=mat.length-1) bottom = mat[presentRow+1][presentCol];
    //         if(presentCol!=0) left = mat[presentRow][presentCol-1];
    //         if(presentCol!=mat[0].length-1) right = mat[presentRow][presentCol+1];
    //         int element = mat[presentRow][presentCol];
    //         if(element>top && element>bottom && element>left && element>right) {
    //             result[0] = presentRow;
    //             result[1] = presentCol;
    //             return result;
    //         }
    //     }
    //    }
       int low=0,high=mat[0].length;
       while(low<=high){
        int mid = low + (high-low)/2; // col
        int max = Integer.MIN_VALUE,ind=-1;
            for(int i=0;i<mat.length;i++){
                if(mat[i][mid]>max){
                    max = mat[i][mid];
                    ind=i;
                }
            }
             int top=-1,bottom=-1,left=-1,right=-1;
           
            if(mid!=0) left = mat[ind][mid-1];
            if(mid!=mat[0].length-1) right = mat[ind][mid+1];
            if(max>left&&max>right) {
                result[0] = ind;
                result[1]=mid;
                return result;
            }
            else if(left>max) high = mid-1;
            else low=mid+1; // to the right i have peak
       }
        return result;
    }
}
