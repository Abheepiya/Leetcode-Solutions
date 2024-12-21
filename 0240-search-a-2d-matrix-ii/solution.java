class Solution {
    private static boolean isPresent(int [] row,int target){
        int low=0,high=row.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(row[mid]==target) return true;
            else if(row[mid]<target) low = mid + 1;
            else high = mid -1;
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(matrix[i][j] == target) return true;
        //     }
        // }
        // for(int i=0;i<matrix.length;i++){
        //     if(target>=matrix[i][0] && target<=matrix[i][matrix[0].length-1]){
        //         boolean present = isPresent(matrix[i],target);
        //         if(present == true) return true;
        //     }
        // }
        // start from top right
        int row = 0, col = matrix[0].length-1;
        while(row<matrix.length&&col>=0){
            if(matrix[row][col]==target) return true;
            else if(target<matrix[row][col]) col--;
            // target is greater than present element then go to next row
            // since in this row ka left side it is less than target too
            else row++;
        }
        return false;
    }
}
