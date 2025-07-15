class Solution {
    
//     private static int helper(List<Integer> res, int rowIndex, int i, int j, int currRow){
//         if (i == 0 || j == currRow + 1) return 1;
        
//     }
    public List<Integer> getRow(int rowIndex) {
       // find for ith row and jth column 
        // column = row+1
        // for each row col pair find the num and put it inside the list
        
        // if i == 0 or j == col return 1
        // if the i==rowIndex then add each one to the list and when j == col return the list
        
        List<Integer> res = new ArrayList<Integer>();
        
        // helper(res,rowIndex,rowIndex, rowIndex+1, rowIndex);
        for(int i=0;i<=rowIndex;i++){
            List<Integer> temp = new ArrayList<Integer>();
            for(int j=0;j<=i;j++){
                if (j==0 || j==i) temp.add(1);
                else
                temp.add(res.get(j - 1) + res.get(j));
            }
            res = temp;
        }
        return res;
    }
}
