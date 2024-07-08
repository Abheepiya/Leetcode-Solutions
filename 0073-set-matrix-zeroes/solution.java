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

        // boolean row[]=new boolean[m];
        // boolean col[]=new boolean[n];
        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         if(matrix[i][j]==0){
        //             row[i]=true;
        //             col[j]=true;
        //         }
        //     }
        // }

        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         if(row[i]==true||col[j]==true){
        //             matrix[i][j]=0;
        //         }
        //     }
        // }
boolean zerothRow=false;
for(int i=0;i<n;i++){
    //check if 0th row has zero
    if(matrix[0][i]==0){
    zerothRow=true;
break;
    }
}
boolean zerothCol=false;
for(int i=0;i<m;i++){
    //check if 0th col is zero
    if(matrix[i][0]==0){
    zerothCol=true;
break;
    }
}
        //other than zeroth row and zeroth col
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                        //make that row zero
                    matrix[i][0]=0;//that row index indicates it needs to be zero
                    //make the col zero
                    matrix[0][j]=0;//that col index index it needs to be zero
                    //consideres the 0 th row and 0th col to store
                    }
                }
            
        }
        //other than 0 col and row
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][0]==0||matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }

        if(zerothRow){
            for(int j=0;j<n;j++){
                matrix[0][j]=0;
            }
        }
        if(zerothCol){
            for(int i=0;i<m;i++){
                matrix[i][0]=0;
            }
        }
    }
}
