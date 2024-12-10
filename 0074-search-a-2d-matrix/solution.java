class Solution {
    private static boolean binarySearch(int arr[],int target){
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target) return true;
            else if(arr[mid]<target) low = mid+1;
            else high = mid-1;
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(matrix[i][j]==target) return true;
        //     }
        // }
        // return false;
        // ArrayList<Integer> arr = new ArrayList<>(matrix);
        // Collections.sort(arr);
        // int low=0,high=arr.size();
        // while(low<=high){
        //     int mid = low + (high-low)/2;
        //     int ele = arr.get(i);
        //     if(ele == target) return true;
        //     else if(ele<target) low = mid +1;
        //     else high = mid-1;
        // }

        // each row is the !D array
        // do a binary serach insead of linear

        // for(int i=0;i<matrix.length;i++){
        //     if(target>=matrix[i][0] && target<=matrix[i][matrix[0].length-1]){
        //         // binary search
        //        return binarySearch(matrix[i],target);
        //     }
        // }
        int n=matrix.length,m=matrix[0].length;
        int low=0,high=n*m-1;
        while(low<=high){
             int mid = low + (high-low)/2;
             int row = mid/m;
             int col = mid%m;
             if(matrix[row][col]==target) return true;
             else if(matrix[row][col]<target) low = mid+1;
             else high = mid -1;
        }
        return false;
    }
}
