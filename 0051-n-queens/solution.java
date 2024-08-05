class Solution {
    private boolean place(int row,int col[]){
        for(int i=0;i<row;i++){
            if(col[i]==col[row]||(Math.abs(i-row)==Math.abs(col[i]-col[row])))
            return false;
        }
        return true;
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        int col[]=new int[n];
        int row=0;
        col[row]=-1;
        while(row!=-1){
            col[row]+=1;
            while(col[row]<n&&!place(row,col))
            col[row]+=1;
            if(col[row]<n){
                if(row==n-1){//all elements are placed
                    List<String> board=new ArrayList<>();//row
                    for(int i=0;i<n;i++){
                        String rowString="";
                        for(int j=0;j<n;j++){
                            if(col[i]==j)//queen is placed here
                            rowString+='Q';
                            else
                            rowString+='.';
                        }
                        board.add(rowString);
                    }
                        ans.add(board);
                }
                else{
                    row=row+1;
                    col[row]=-1;
                }
            }
            else{
                row--;//backtrack
            }
        }
        return ans;
    }
}
