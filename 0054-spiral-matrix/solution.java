class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int topRow=0,bottomRow=m-1,leftCol=0,rightCol=n-1;
        ArrayList<Integer> result=new ArrayList<>();
        while(topRow<=bottomRow&&leftCol<=rightCol){
            //to print from left to right
            for(int i=leftCol;i<=rightCol;i++){
                result.add(matrix[topRow][i]);//col changes
            }
            topRow++;
            //top tto bottom
            for(int i=topRow;i<=bottomRow;i++){
                result.add(matrix[i][rightCol]); //row changes
            }
            rightCol--;
            //right to left
            if(topRow<=bottomRow){
                  for(int i=rightCol;i>=leftCol;i--){
                result.add(matrix[bottomRow][i]);//col changes
            }
            bottomRow--;
            }
            //bottom to up
            if(leftCol<=rightCol){
                for(int i=bottomRow;i>=topRow;i--){
                result.add(matrix[i][leftCol]);//row changes
            }
            leftCol++;
            }
            
        }
    return result;
    }
}
