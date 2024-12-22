class Solution {
    public int[] findPeakGrid(int[][] mat) {
        // left = -1 right = -1 top = -1 bottom = -1

        // row, before entering inner loop
        // if presentRow - 1 is possible then update the top 
        // if presentRow + 1 is possible then update the bottom

        // col , in inner loop
        // if presentCol - 1 is possible then update the left 
        // if presentCol + 1 is possible then update the right
       
       // if present is greater than all those return the presentRow and presentCol
        int result[] = new int[2];
        result[0]=-1;
        result[1]=-1;
       for(int presentRow = 0; presentRow<mat.length; presentRow++){
        for(int presentCol = 0; presentCol<mat[0].length; presentCol++){
        int top=-1,bottom=-1,left=-1,right=-1;
            if(presentRow!=0) top = mat[presentRow-1][presentCol];
            if(presentRow!=mat.length-1) bottom = mat[presentRow+1][presentCol];
            if(presentCol!=0) left = mat[presentRow][presentCol-1];
            if(presentCol!=mat[0].length-1) right = mat[presentRow][presentCol+1];
            int element = mat[presentRow][presentCol];
            if(element>top && element>bottom && element>left && element>right) {
                result[0] = presentRow;
                result[1] = presentCol;
                return result;
            }
        }
       }
        return result;
    }
}
