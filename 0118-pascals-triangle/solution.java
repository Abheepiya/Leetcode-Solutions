class Solution {
    public List<List<Integer>> generate(int numRows) {
         List<List<Integer>> result=new ArrayList<>();
        // for(int i=0;i<numRows;i++){
        //     result.get(i).set(0,1);
        //     result.get(i).set(i,1);
        //     for(int j=1;j<=i-1;j++){
        //         if(i-1>0)
        //         result.get(i).set(j,(result.get(i-1).get(j-1)+result.get(i-1).get(j)));
        //     }
        // }
         for(int i=0;i<numRows;i++){
            List<Integer> tempRow=new ArrayList<>();
            //per col add elements results in a row
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    tempRow.add(1);
                }
                else{
                    tempRow.add(result.get(i-1).get(j-1)+result.get(i-1).get(j));
                }
            }
            result.add(tempRow);
        }
        return result;
    }
}
