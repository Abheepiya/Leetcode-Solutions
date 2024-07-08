class Solution {
    public void setZeroes(int[][] matrix) {
      //  ArrayList<Integer> row=new ArrayList<>();
       // ArrayList<Integer> col=new ArrayList<>();
        int m=matrix.length;
        int n=matrix[0].length;
        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         if(matrix[i][j]==0){
        //             row.add(i);
        //             col.add(j);
        //         }
        //     }
        // }
       
        // for(int i=0;i<row.size();i++){
        //     int r=row.get(i);
        //     for(int j=0;j<n;j++)
        //     matrix[r][j]=0;
        // }

        // for(int i=0;i<col.size();i++){
        //     int c=col.get(i);
        //     for(int j=0;j<m;j++)
        //     matrix[j][c]=0;
        // }

        boolean row[]=new boolean[m];
        boolean col[]=new boolean[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    row[i]=true;
                    col[j]=true;
                }
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(row[i]==true||col[j]==true){
                    matrix[i][j]=0;
                }
            }
        }
    }
}
